package jp.co.softbank.nexterp.gen.congestion.dao;

import java.util.List;

import jp.co.softbank.nexterp.gen.congestion.entity.MGenBaseInformation;
import jp.co.softbank.nexterp.gen.congestion.entity.MGenBaseInformationExample;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBase;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBaseExample;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBaseKey;

public interface CongestionDao {
    List<MGenBaseInformation> selectBaseInfo(MGenBaseInformationExample example);
    void cleanFavoriteBase(TGenFavoriteBaseExample example);
    List<TGenFavoriteBase> selectFavoriteBase(TGenFavoriteBaseExample example);
    TGenFavoriteBase selectFavoriteBaseOne(TGenFavoriteBase record);
    void insertFavoriteBase(TGenFavoriteBase record);
    void deleteFavoriteBase(TGenFavoriteBaseKey key);
}
