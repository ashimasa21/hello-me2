package jp.co.softbank.nexterp.gen.congestion.entity;

import java.util.ArrayList;
import java.util.List;

public class MGenBaseInformationExample {
    private String orderByClause;
    private List<Criteria> oredCriteria = new ArrayList<>();

    public Criteria or() {
        Criteria c = new Criteria();
        oredCriteria.add(c);
        return c;
    }

    public void setOrderByClause(String orderByClause) { this.orderByClause = orderByClause; }
    public String getOrderByClause() { return orderByClause; }

    public static class Criteria {
        public Criteria andCompanyCodeEqualTo(String companyCode) { return this; }
        public Criteria andLogicalDeleteFlgEqualTo(boolean b) { return this; }
    }
}
