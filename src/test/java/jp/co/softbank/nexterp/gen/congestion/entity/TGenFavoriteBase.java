package jp.co.softbank.nexterp.gen.congestion.entity;

import java.util.Date;

public class TGenFavoriteBase {
    private String employeeNo;
    private String companyCode;
    private Integer baseSequentialNo;
    private String baseId;
    private Integer floorId;
    private String createUserId;
    private Date createDate;
    private String updateUserId;
    private Date updateDate;

    // getters and setters
    public String getEmployeeNo() { return employeeNo; }
    public void setEmployeeNo(String employeeNo) { this.employeeNo = employeeNo; }
    public String getCompanyCode() { return companyCode; }
    public void setCompanyCode(String companyCode) { this.companyCode = companyCode; }
    public Integer getBaseSequentialNo() { return baseSequentialNo; }
    public void setBaseSequentialNo(Integer baseSequentialNo) { this.baseSequentialNo = baseSequentialNo; }
    public String getBaseId() { return baseId; }
    public void setBaseId(String baseId) { this.baseId = baseId; }
    public Integer getFloorId() { return floorId; }
    public void setFloorId(Integer floorId) { this.floorId = floorId; }
    public String getCreateUserId() { return createUserId; }
    public void setCreateUserId(String createUserId) { this.createUserId = createUserId; }
    public Date getCreateDate() { return createDate; }
    public void setCreateDate(Date createDate) { this.createDate = createDate; }
    public String getUpdateUserId() { return updateUserId; }
    public void setUpdateUserId(String updateUserId) { this.updateUserId = updateUserId; }
    public Date getUpdateDate() { return updateDate; }
    public void setUpdateDate(Date updateDate) { this.updateDate = updateDate; }
}
