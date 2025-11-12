package jp.co.softbank.nexterp.gen.congestion.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import jp.co.softbank.nexterp.gen.congestion.dao.CongestionDao;
import jp.co.softbank.nexterp.gen.congestion.entity.MGenBaseInformation;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBase;
import jp.co.softbank.nexterp.gen.congestion.entity.TGenFavoriteBaseKey;
import jp.co.softbank.nexterp.gen.congestion.model.BaseModel;
import jp.co.softbank.nexterp.gen.congestion.model.FavoriteBaseModel;
import jp.co.softbank.nexterp.framework.util.PrefsUtils;
import jp.co.softbank.nexterp.framework.util.SessionUtils;

@ExtendWith(MockitoExtension.class)
public class CongestionServiceTest {

    @Mock
    CongestionDao congestionDao;

    static MockedStatic<PrefsUtils> prefsStatic;
    static MockedStatic<SessionUtils> sessionStatic;

    @BeforeAll
    public static void beforeAll() {
        // set up static mocks; actual stubbing done per-test
        prefsStatic = mockStatic(PrefsUtils.class);
        sessionStatic = mockStatic(SessionUtils.class);
    }

    @AfterAll
    public static void afterAll() {
        prefsStatic.close();
        sessionStatic.close();
    }

    private CongestionService prepareService() throws Exception {
        CongestionService svc = new CongestionService();
        // inject mock DAO
        Field f = CongestionService.class.getDeclaredField("congestionDao");
        f.setAccessible(true);
        f.set(svc, congestionDao);
        return svc;
    }

    @Test
    public void testGetBaseInfoMaster() throws Exception {
        // setup
        prefsStatic.when(() -> PrefsUtils.getPrefs(anyString(), anyString())).thenReturn("COMP01");

        MGenBaseInformation e = new MGenBaseInformation();
        e.setSequentialNo(1);
        e.setBaseId("B001");
        e.setFloorId(2);
        e.setBaseCategoryCode("C1");
        e.setBaseCooperation("Y");
        e.setFloorCooperation("N");
        e.setSeatCooperation("Y");
        e.setBaseHrmCooperation("HR");
        e.setFloorHrmCooperation("FHR");
        e.setDispOrder(10);
        e.setCalendarId("CAL1");

        when(congestionDao.selectBaseInfo(any())).thenReturn(Arrays.asList(e));

        CongestionService svc = prepareService();

        List<BaseModel> list = svc.getBaseInfoMaster();
        assertNotNull(list);
        assertEquals(1, list.size());
        BaseModel m = list.get(0);
        assertEquals(Integer.valueOf(1), m.getSequentialNo());
        assertEquals("B001", m.getBaseId());
    }

    @Test
    public void testInsertAndDeleteFavorite() throws Exception {
        // static mocks
        sessionStatic.when(SessionUtils::getUserId).thenReturn("user01");
        prefsStatic.when(() -> PrefsUtils.getPrefs(anyString(), anyString())).thenReturn("COMP01");

        CongestionService svc = prepareService();

        // insertFavorite: selectFavoriteBaseOne returns null so insertFavoriteBase called
        FavoriteBaseModel model = new FavoriteBaseModel();
        model.setBaseSequentialNo(100);
        model.setBaseId("B001");
        model.setFloorId(1);

        when(congestionDao.selectFavoriteBaseOne(any())).thenReturn(null);

        FavoriteBaseModel ret = svc.insertFavorite(model);
        assertEquals(model, ret);
        verify(congestionDao).insertFavoriteBase(any());

        // deleteFavorite: verify deleteFavoriteBase called with expected key
        doNothing().when(congestionDao).deleteFavoriteBase(any(TGenFavoriteBaseKey.class));
        FavoriteBaseModel del = svc.deleteFavorite("B001", 100);
        assertEquals("B001", del.getBaseId());
        verify(congestionDao).deleteFavoriteBase(any(TGenFavoriteBaseKey.class));
    }

    @Test
    public void testGetFavoriteList() throws Exception {
        sessionStatic.when(SessionUtils::getUserId).thenReturn("user01");
        prefsStatic.when(() -> PrefsUtils.getPrefs(anyString(), anyString())).thenReturn("COMP01");

        TGenFavoriteBase f = new TGenFavoriteBase();
        f.setBaseSequentialNo(5);
        f.setBaseId("B002");
        f.setFloorId(3);

        // cleanFavoriteBase is void
        doNothing().when(congestionDao).cleanFavoriteBase(any());
        when(congestionDao.selectFavoriteBase(any())).thenReturn(Arrays.asList(f));

        CongestionService svc = prepareService();
        List<FavoriteBaseModel> list = svc.getFavoriteList();
        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals("B002", list.get(0).getBaseId());
    }
}
