package jp.co.softbank.nexterp.gen.congestion.entity;

import java.util.ArrayList;
import java.util.List;

public class TGenFavoriteBaseExample {
    private List<Criteria> oredCriteria = new ArrayList<>();

    public Criteria or() {
        Criteria c = new Criteria();
        oredCriteria.add(c);
        return c;
    }

    public static class Criteria {
        public Criteria andEmployeeNoEqualTo(String emp) { return this; }
        public Criteria andCompanyCodeEqualTo(String comp) { return this; }
    }
}
