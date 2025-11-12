package jp.co.softbank.nexterp.gen.congestion.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.softbank.nexterp.framework.Enum.COM_PREFS_PARAMETER;
import jp.co.softbank.nexterp.framework.Enum.DOMAIN_ID;
import jp.co.softbank.nexterp.framework.exception.NextERPException;
import jp.co.softbank.nexterp.framework.service.AbstNextERPService;
import jp.co.softbank.nexterp.framework.util.PrefsUtils;
import jp.co.softbank.nexterp.framework.util.SessionUtils;
import jp.co.softbank.nexterp.gen.congestion.dao.CongestionDao;
import jp.co.softbank.nexterp.gen.congestion.entity.MGenBaseInformation;
import jp.co.softbank.nexterp.gen.congestion.entity.MGenBaseInformationExample;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBase;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBaseExample;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBaseKey;
import jp.co.softbank.nexterp.gen.congestion.model.BaseModel;
import jp.co.softbank.nexterp.gen.congestion.model.FavoriteBaseModel;

/**
 * 混雑可視化サービス
 * @author dev6918790g6
 *
 */
@Service
public class CongestionService extends AbstNextERPService {

    /** 混雑可視化DAO */
    @Autowired
    private CongestionDao congestionDao;

    /**
     * 拠点情報マスタ取得
     * @return
     * @throws NextERPException
     */
    public List<BaseModel> getBaseInfoMaster() throws NextERPException {
        List<BaseModel> retList = new ArrayList<>();

        // ユーザ設定会社コードを取得
        String companyId = PrefsUtils.getPrefs(DOMAIN_ID.COM.getValue(), COM_PREFS_PARAMETER.COMPANY_ID.getValue());

        // 拠点情報マスタを検索
        MGenBaseInformationExample example = new MGenBaseInformationExample();
        example.or().andCompanyCodeEqualTo(companyId).andLogicalDeleteFlgEqualTo(false);
        example.setOrderByClause("DISP_ORDER");

        for (MGenBaseInformation entity : this.congestionDao.selectBaseInfo(example)) {
            // 返却用モデルを設定
            BaseModel model = new BaseModel();

            model.setSequentialNo(entity.getSequentialNo());
            model.setBaseId(entity.getBaseId());
            model.setFloorId(entity.getFloorId());
            model.setBaseCategoryCode(entity.getBaseCategoryCode());
            model.setBaseCooperation(entity.getBaseCooperation());
            model.setFloorCooperation(entity.getFloorCooperation());
            model.setSeatCooperation(entity.getSeatCooperation());
            model.setBaseHrmCooperation(entity.getBaseHrmCooperation());
            model.setFloorHrmCooperation(entity.getFloorHrmCooperation());
            model.setDispOrder(entity.getDispOrder());
            model.setCalendarId(entity.getCalendarId());

            retList.add(model);
        }

        return retList;
    }

    /**
     * よく行く場所取得
     * @return
     * @throws NextERPException
     */
    public List<FavoriteBaseModel> getFavoriteList() throws NextERPException {
        List<FavoriteBaseModel> retList = new ArrayList<>();

        // ユーザーIDを取得
        String userId = SessionUtils.getUserId();

        // ユーザ設定会社コードを取得
        String companyId = PrefsUtils.getPrefs(DOMAIN_ID.COM.getValue(), COM_PREFS_PARAMETER.COMPANY_ID.getValue());

        TGenFavoriteBaseExample example = new TGenFavoriteBaseExample();
        example.or().andEmployeeNoEqualTo(userId).andCompanyCodeEqualTo(companyId);

        // 論理削除済み拠点削除
        this.congestionDao.cleanFavoriteBase(example);
        // よく行く場所を検索
        for (TGenFavoriteBase entity : this.congestionDao.selectFavoriteBase(example)) {
            // 返却用モデルを設定
            FavoriteBaseModel model = new FavoriteBaseModel();

            model.setBaseSequentialNo(entity.getBaseSequentialNo());
            model.setBaseId(entity.getBaseId());
            model.setFloorId(entity.getFloorId());

            retList.add(model);
        }

        return retList;
    }

    /**
     * よく行く場所登録
     * @param model
     * @return
     * @throws NextERPException
     */
    public FavoriteBaseModel insertFavorite(FavoriteBaseModel model) throws NextERPException {

        // ユーザーIDを取得
        String userId = SessionUtils.getUserId();

        // ユーザ設定会社コードを取得
        String companyId = PrefsUtils.getPrefs(DOMAIN_ID.COM.getValue(), COM_PREFS_PARAMETER.COMPANY_ID.getValue());

        // 処理日時
        Date current = new Date();

        TGenFavoriteBase record = new TGenFavoriteBase();
        record.setEmployeeNo(userId);
        record.setCompanyCode(companyId);
        record.setBaseSequentialNo(model.getBaseSequentialNo());
        record.setBaseId(model.getBaseId());
        record.setFloorId(model.getFloorId());
        record.setCreateUserId(userId);
        record.setCreateDate(current);
        record.setUpdateUserId(userId);
        record.setUpdateDate(current);

        if (this.congestionDao.selectFavoriteBaseOne(record) == null) {
            this.congestionDao.insertFavoriteBase(record);
        }

        return model;
    }

    /**
     * よく行く場所削除
     * @param baseId 拠点ID
     * @return
     * @throws NextERPException
     */
	public FavoriteBaseModel deleteFavorite(String baseId, Integer baseSequentialNo) throws NextERPException {
        FavoriteBaseModel ret = new FavoriteBaseModel();
        ret.setBaseId(baseId);
        ret.setBaseSequentialNo(baseSequentialNo);

        // ユーザーIDを取得
        String userId = SessionUtils.getUserId();

        // ユーザ設定会社コードを取得
        String companyId = PrefsUtils.getPrefs(DOMAIN_ID.COM.getValue(), COM_PREFS_PARAMETER.COMPANY_ID.getValue());

        TGenFavoriteBaseKey key = new TGenFavoriteBaseKey();
        key.setEmployeeNo(userId);
        key.setCompanyCode(companyId);
        key.setBaseId(ret.getBaseId());
        key.setBaseSequentialNo(ret.getBaseSequentialNo());


        this.congestionDao.deleteFavoriteBase(key);

        return ret;
    }
}
