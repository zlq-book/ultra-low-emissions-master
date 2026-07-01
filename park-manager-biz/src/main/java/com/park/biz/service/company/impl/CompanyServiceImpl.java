package com.park.biz.service.company.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.park.biz.domain.bo.company.CompanyBo;
import com.park.biz.domain.entity.company.*;
import com.park.biz.domain.entity.drain.DrainDeviceRelation;
import com.park.biz.domain.entity.drain.DrainIntoRiverArchives;
import com.park.biz.domain.entity.patrol.*;
import com.park.biz.domain.vo.company.*;
import com.park.biz.domain.vo.drain.DrainIntoRiverArchivesVo;
import com.park.biz.manager.CompanyGradedManager;
import com.park.biz.manager.UserManager;
import com.park.biz.mapper.*;
import com.park.biz.service.company.ICompanyService;
import com.park.biz.third.epc.config.EpcConfig;
import com.park.common.core.domain.PageQuery;
import com.park.common.core.mybatisplus.core.ServicePlusImpl;
import com.park.common.core.page.TableDataInfo;
import com.park.common.enums.DelFlagEnum;
import com.park.common.enums.device.DeviceRelationTypeEnum;
import com.park.common.exception.ServiceException;
import com.park.common.utils.BeanCopyUtils;
import com.park.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.json.JSONArray;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * 企业Service业务层处理
 *
 * @author park
 * @date 2022-01-04
 */
@Service
@RequiredArgsConstructor
public class CompanyServiceImpl extends ServicePlusImpl<CompanyMapper, Company, CompanyVo> implements ICompanyService {

    private final CompanyComplaintMapper companyComplaintMapper;
    private final CompanyDrainLicenseMapper companyDrainLicenseMapper;
    private final CompanyDrainRecordMapper companyDrainRecordMapper;
    private final CompanyEmergencyPlanMapper companyEmergencyPlanMapper;
    private final CompanyEpAcceptanceMapper companyEpAcceptanceMapper;
    private final CompanyEpFacilityMapper companyEpFacilityMapper;
    private final CompanyProductMapper companyProductMapper;
    private final CompanyProjectMapper companyProjectMapper;
    private final CompanySewageMapper companySewageMapper;
    private final CompanySewageLicenseMapper companySewageLicenseMapper;
    private final CompanyUsewaterRecordMapper companyUsewaterRecordMapper;
    private final CompanyWaterBalanceMapper companyWaterBalanceMapper;
    private final DrainDeviceRelationMapper drainDeviceRelationMapper;
    private final DrainIntoRiverArchivesMapper intoRiverArchivesMapper;
    private final PatrolCompanyMapper patrolCompanyMapper;
    private final PatrolStaffMapper patrolStaffMapper;
    private final PatrolPlanMapper patrolPlanMapper;
    private final PatrolPlanPointMapper patrolPlanPointMapper;
    private final PatrolTaskMapper patrolTaskMapper;
    private final PatrolTaskPointMapper patrolTaskPointMapper;
    private final CompanyAreaMapper companyAreaMapper;
    private final CompanyGradedMapper companyGradedMapper;
    private final CompanyProblemMapper companyProblemMapper;
    private final CompanySpecialMapper companySpecialMapper;
    private final CompanyPatrolFormMapper companyPatrolFormMapper;

    private final UserManager userManager;

    private final EpcConfig epcConfig;

    @Override
    public CompanyVo queryById(Long id) {
//        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
//        if (loginUserCompanyId != null && !loginUserCompanyId.equals(id)) {
//            throw new ServiceException("无权访问该数据");
//        }
        return getVoById(id);
    }

    @Override
    public CompanyVo info(Long id) {
        CompanyVo vo = getVoById(id);
        if (vo == null) {
            return null;
        }
        //企业生产信息
        List<CompanyProductVo> companyProductVoList = companyProductMapper.selectVoList(
            Wrappers.<CompanyProduct>query().lambda()
                .eq(CompanyProduct::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyProduct::getCompanyId, vo.getId())
            , CompanyProductVo.class
        );
        //企业排污信息
        List<CompanySewageVo> companySewageVoList = companySewageMapper.selectVoList(
            Wrappers.<CompanySewage>query().lambda()
                .eq(CompanySewage::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanySewage::getCompanyId, vo.getId())
            , CompanySewageVo.class
        );
        //排污许可信息
        List<CompanySewageLicenseVo> companySewageLicenseVoList = companySewageLicenseMapper.selectVoList(
            Wrappers.<CompanySewageLicense>query().lambda()
                .eq(CompanySewageLicense::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanySewageLicense::getCompanyId, vo.getId())
            , CompanySewageLicenseVo.class
        );
        //排水许可信息
        List<CompanyDrainLicenseVo> companyDrainLicenseVoList = companyDrainLicenseMapper.selectVoList(
            Wrappers.<CompanyDrainLicense>query().lambda()
                .eq(CompanyDrainLicense::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyDrainLicense::getCompanyId, vo.getId())
            , CompanyDrainLicenseVo.class
        );
        //企业建设项目
        List<CompanyProjectVo> companyProjectVoList = companyProjectMapper.selectVoList(
            Wrappers.<CompanyProject>query().lambda()
                .eq(CompanyProject::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyProject::getCompanyId, vo.getId())
            , CompanyProjectVo.class
        );
        //企业环保验收
        List<CompanyEpAcceptance> companyEpAcceptanceList = companyEpAcceptanceMapper.selectList(
            Wrappers.<CompanyEpAcceptance>query().lambda()
                .eq(CompanyEpAcceptance::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyEpAcceptance::getCompanyId, vo.getId())
        );
        List<CompanyEpAcceptanceVo> companyEpAcceptanceVoList = companyEpAcceptanceList.stream().map(ep -> {
            CompanyEpAcceptanceVo epVo = BeanCopyUtils.copy(ep, CompanyEpAcceptanceVo.class);
            CompanyProject companyProject = companyProjectMapper.selectById(epVo.getProjectId());
            if (companyProject != null) {
                epVo.setProjectType(companyProject.getProjectType());
            }
            return epVo;
        }).collect(Collectors.toList());
        //企业应急预案
        List<CompanyEmergencyPlanVo> companyEmergencyPlanVoList = companyEmergencyPlanMapper.selectVoList(
            Wrappers.<CompanyEmergencyPlan>query().lambda()
                .eq(CompanyEmergencyPlan::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyEmergencyPlan::getCompanyId, vo.getId())
            , CompanyEmergencyPlanVo.class
        );

        //企业信访投诉
        List<CompanyComplaintVo> companyComplaintVoList = companyComplaintMapper.selectVoList(
            Wrappers.<CompanyComplaint>query().lambda()
                .eq(CompanyComplaint::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyComplaint::getCompanyId, vo.getId())
            , CompanyComplaintVo.class
        );

        //企业环保设施
        List<CompanyEpFacilityVo> companyEpFacilityVoList = companyEpFacilityMapper.selectVoList(
            Wrappers.<CompanyEpFacility>query().lambda()
                .eq(CompanyEpFacility::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyEpFacility::getCompanyId, vo.getId())
            , CompanyEpFacilityVo.class
        );

        //企业入河排口档案
        List<DrainIntoRiverArchivesVo> drainIntoRiverArchivesVoList = intoRiverArchivesMapper.selectVoList(
            Wrappers.<DrainIntoRiverArchives>query().lambda()
                .eq(DrainIntoRiverArchives::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(DrainIntoRiverArchives::getDrainCompanyId, vo.getId())
            , DrainIntoRiverArchivesVo.class
        );

        vo.setCompanyProductVoList(companyProductVoList);
        vo.setCompanySewageVoList(companySewageVoList);
        vo.setCompanySewageLicenseVoList(companySewageLicenseVoList);
        vo.setCompanyDrainLicenseVoList(companyDrainLicenseVoList);
        vo.setCompanyProjectVoList(companyProjectVoList);
        vo.setCompanyEpAcceptanceVoList(companyEpAcceptanceVoList);
        vo.setCompanyEmergencyPlanVoList(companyEmergencyPlanVoList);
        vo.setCompanyComplaintVoList(companyComplaintVoList);
        vo.setCompanyEpFacilityVoList(companyEpFacilityVoList);
        vo.setDrainIntoRiverArchivesVoList(drainIntoRiverArchivesVoList);
        return vo;
    }

    @Override
    public CompanyVo queryInfoByCreditCode(String creditCode) {
        CompanyVo companyVo = baseMapper.selectVoOne(
            Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(Company::getCompanyCreditCode, creditCode)
            , voClass);
        if (companyVo == null) {
            return null;
        }
        return info(companyVo.getId());
    }

    @Override
    public TableDataInfo<CompanyVo> queryPageList(CompanyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<Company> lqw = buildQueryWrapper(bo);
        Page<CompanyVo> result = pageVo(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    @Override
    public List<CompanyVo> queryList(CompanyBo bo) {
        LambdaQueryWrapper<Company> lqw = buildQueryWrapper(bo);
        return listVo(lqw);
    }

    private LambdaQueryWrapper<Company> buildQueryWrapper(CompanyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<Company> lqw = Wrappers.lambdaQuery();
        //用户企业筛选
//        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
//        lqw.eq(loginUserCompanyId != null, Company::getId, loginUserCompanyId);
        lqw.in(bo.getIdList() != null, Company::getId, bo.getIdList());
        lqw.like(StringUtils.isNotBlank(bo.getCompanyName()), Company::getCompanyName, bo.getCompanyName());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyCreditCode()), Company::getCompanyCreditCode,
            bo.getCompanyCreditCode());
        lqw.eq(StringUtils.isNotBlank(bo.getIndustryType()), Company::getIndustryType, bo.getIndustryType());
        lqw.eq(bo.getEmissionType() != null, Company::getEmissionType, bo.getEmissionType());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyArea()), Company::getCompanyArea, bo.getCompanyArea());
        lqw.eq(bo.getDeptId() != null, Company::getDeptId, bo.getDeptId());
        lqw.like(StringUtils.isNotBlank(bo.getDeptName()), Company::getDeptName, bo.getDeptName());
        lqw.eq(bo.getManageUserId() != null, Company::getManageUserId, bo.getManageUserId());
        lqw.like(StringUtils.isNotBlank(bo.getManageUserName()), Company::getManageUserName, bo.getManageUserName());
        lqw.eq(StringUtils.isNotBlank(bo.getLegalPerson()), Company::getLegalPerson, bo.getLegalPerson());
        lqw.eq(StringUtils.isNotBlank(bo.getRegisteredCapital()), Company::getRegisteredCapital,
            bo.getRegisteredCapital());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyPhone()), Company::getCompanyPhone, bo.getCompanyPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyImg()), Company::getCompanyImg, bo.getCompanyImg());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyLongitude()), Company::getCompanyLongitude,
            bo.getCompanyLongitude());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyLatitude()), Company::getCompanyLatitude, bo.getCompanyLatitude());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyPosition()), Company::getCompanyPosition, bo.getCompanyPosition());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyAddress()), Company::getCompanyAddress, bo.getCompanyAddress());
        lqw.eq(bo.getAreaId() != null, Company::getAreaId, bo.getAreaId());
        lqw.eq(bo.getIsWater() != null, Company::getIsWater, bo.getIsWater());
        lqw.eq(bo.getIsGasCompany() != null, Company::getIsGasCompany, bo.getIsGasCompany());
        lqw.eq(bo.getIsSolidWasteCompany() != null, Company::getIsSolidWasteCompany, bo.getIsSolidWasteCompany());
        lqw.eq(bo.getIsZeroDirectCompany() != null, Company::getIsZeroDirectCompany, bo.getIsZeroDirectCompany());
        lqw.eq(bo.getIsImportantCompany() != null, Company::getIsImportantCompany, bo.getIsImportantCompany());
        lqw.orderByDesc(Company::getId);
        return lqw;
    }

    @Override
//    @Transactional(rollbackFor = Exception.class)
    public Boolean insertByBo(CompanyBo bo) {
        Company creditCodeCompany = baseMapper.selectOne(
            Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(Company::getCompanyCreditCode, bo.getCompanyCreditCode())
        );
        if (creditCodeCompany != null) {
            bo.setId(creditCodeCompany.getId());
            return updateByBo(bo);
        }

        Company add = BeanUtil.toBean(bo, Company.class);
        if(StringUtils.isBlank(add.getIndustryType())){
            add.setIndustryType("其他");
        }
        validEntityBeforeSave(add);
        boolean flag = save(add);
        if (flag) {
            bo.setId(add.getId());
        }
//        System.out.println("执行前时间为：" + DateUtil.date(System.currentTimeMillis()));
//        ExecutorService executor = Executors.newSingleThreadExecutor();
//        executor.submit(() -> companyGradedManager.countProblemScore());
//        executor.shutdown();
//        CompletableFuture.runAsync(() ->
//            companyGradedManager.countProblemScore()
//        );

//        companyGradedManager.countProblemScore();//更新企业分级管理分值
//        System.out.println("执行后时间为：" + DateUtil.date(System.currentTimeMillis()));
        //新增巡检公司
//        PatrolCompany patrolCompany = new PatrolCompany();
//        patrolCompany.setCompanyId(add.getId());
//        patrolCompany.setCompanyNo(BizNoUtil.getPatrolCompanyNo(patrolCompanyMapper.selectLastNo()));
//        patrolCompany.setCompanyName(add.getCompanyName());
//        patrolCompany.setPrincipalId(add.getManageUserId());
//        patrolCompany.setPrincipalName(add.getManageUserName());
//        patrolCompany.setDataSource(PatrolCompanySourceEnum.COMPANY_SYNC.getCode());
//        patrolCompany.setPatrolType(PatrolTypeEnum.EP_FACILITY.getCode());
//        patrolCompany.setTrustDeptId(add.getDeptId());
//        patrolCompany.setTrustDeptName(add.getDeptName());
//        patrolCompany.setIsFreeze(YesNoEnum.NO.getCode());
//        patrolCompanyMapper.insert(patrolCompany);

        //新增该公司巡检管理员
//        PatrolStaff patrolStaff = new PatrolStaff();
//        patrolStaff.setPatrolCompanyId(patrolCompany.getId());
//        patrolStaff.setPatrolCompanyName(patrolCompany.getCompanyName());
//        patrolStaff.setCompanyId(patrolCompany.getCompanyId());
//        patrolStaff.setStaffType(PatrolStaffTypeEnum.MANAGER.getCode());
//        patrolStaff.setSysUserId(patrolCompany.getPrincipalId());
//        patrolStaffMapper.insert(patrolStaff);
        return flag;
    }

    @Override
    public Boolean updateByBo(CompanyBo bo) {
        Company update = BeanUtil.toBean(bo, Company.class);
        validEntityBeforeSave(update);

        //修改巡检数据
//        PatrolCompany patrolCompany = patrolCompanyMapper.selectOne(
//            Wrappers.<PatrolCompany>query().lambda()
//                .eq(PatrolCompany::getDelFlag, DelFlagEnum.OK.getCode())
//                .eq(PatrolCompany::getDataSource, PatrolCompanySourceEnum.COMPANY_SYNC.getCode())
//                .eq(PatrolCompany::getCompanyId, bo.getId())
//        );
//        if (patrolCompany != null) {
//            //修改企业同步的巡检公司数据
//            PatrolCompany editPatrolCompany = new PatrolCompany();
//            editPatrolCompany.setId(patrolCompany.getId());
//            editPatrolCompany.setPrincipalId(update.getManageUserId());
//            editPatrolCompany.setPrincipalName(update.getManageUserName());
//            editPatrolCompany.setTrustDeptId(update.getDeptId());
//            editPatrolCompany.setTrustDeptName(update.getDeptName());
//            patrolCompanyMapper.updateById(editPatrolCompany);
//
//            //修改该巡检公司管理员
//            PatrolStaff patrolStaff = patrolStaffMapper.selectOne(
//                Wrappers.<PatrolStaff>query().lambda()
//                    .eq(PatrolStaff::getDelFlag, DelFlagEnum.OK.getCode())
//                    .eq(PatrolStaff::getPatrolCompanyId, patrolCompany.getId())
//                    .eq(PatrolStaff::getStaffType, PatrolStaffTypeEnum.MANAGER.getCode())
//            );
//            if (patrolStaff != null) {
//                PatrolStaff editPatrolStaff = new PatrolStaff();
//                editPatrolStaff.setId(patrolStaff.getId());
//                editPatrolStaff.setSysUserId(update.getManageUserId());
//                patrolStaffMapper.updateById(editPatrolStaff);
//            }
//        }
        return updateById(update);
    }

    /**
     * 保存前的数据校验
     *
     * @param entity 实体类数据
     */
    private void validEntityBeforeSave(Company entity) {
        if (StringUtils.isBlank(entity.getCompanyCreditCode())) {
            throw new ServiceException("企业信用代码不能为空");
        }
        Company creditCodeCompany = baseMapper.selectOne(
            Wrappers.<Company>query().lambda()
                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(Company::getCompanyCreditCode, entity.getCompanyCreditCode())
        );
//        Company manageUserCompany = baseMapper.selectOne(
//            Wrappers.<Company>query().lambda()
//                .eq(Company::getDelFlag, DelFlagEnum.OK.getCode())
//                .eq(Company::getManageUserId, entity.getManageUserId())
//                .last("limit 1")
//        );

        if (entity.getId() == null) {
            //新增
            if (creditCodeCompany != null) {
                throw new ServiceException("企业" + entity.getCompanyCreditCode() + "已存在");
            }
//            if (manageUserCompany != null) {
//                throw new ServiceException("该管理人员已关联企业");
//            }
        } else {
            //编辑
            Company bean = baseMapper.selectById(entity.getId());
            if (bean == null) {
                throw new ServiceException("企业不存在");
            }
            if (creditCodeCompany != null &&
                !creditCodeCompany.getCompanyCreditCode().equals(bean.getCompanyCreditCode())) {
                throw new ServiceException("企业" + entity.getCompanyCreditCode() + "已存在");
            }
//            if (manageUserCompany != null &&
//                !manageUserCompany.getManageUserId().equals(bean.getManageUserId())) {
//                throw new ServiceException("该管理人员已关联企业");
//            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if (isValid) {
        }
        for (Long id : ids) {
            //删除企业关联数据

            //删除企业分级管理相关数据-by cdl
//            companyGradedMapper.delete(Wrappers.<CompanyGraded>query().lambda().eq(CompanyGraded::getCompanyId, id));
//            companyProblemMapper.delete(Wrappers.<CompanyProblem>query().lambda().eq(CompanyProblem::getCompanyId, id));
//            companySpecialMapper.delete(Wrappers.<CompanySpecial>query().lambda().eq(CompanySpecial::getCompanyId, id));
//            companyPatrolFormMapper.delete(Wrappers.<CompanyPatrolForm>query().lambda().eq(CompanyPatrolForm::getCompanyId, id));


            companyComplaintMapper.delete(
                Wrappers.<CompanyComplaint>query().lambda()
                    .eq(CompanyComplaint::getCompanyId, id)
            );
            companyDrainLicenseMapper.delete(
                Wrappers.<CompanyDrainLicense>query().lambda()
                    .eq(CompanyDrainLicense::getCompanyId, id)
            );
            companyDrainRecordMapper.delete(
                Wrappers.<CompanyDrainRecord>query().lambda()
                    .eq(CompanyDrainRecord::getCompanyId, id)
            );
            companyEmergencyPlanMapper.delete(
                Wrappers.<CompanyEmergencyPlan>query().lambda()
                    .eq(CompanyEmergencyPlan::getCompanyId, id)
            );
            companyEpAcceptanceMapper.delete(
                Wrappers.<CompanyEpAcceptance>query().lambda()
                    .eq(CompanyEpAcceptance::getCompanyId, id)
            );
            companyEpFacilityMapper.delete(
                Wrappers.<CompanyEpFacility>query().lambda()
                    .eq(CompanyEpFacility::getCompanyId, id)
            );
            companyProductMapper.delete(
                Wrappers.<CompanyProduct>query().lambda()
                    .eq(CompanyProduct::getCompanyId, id)
            );
            companyProjectMapper.delete(
                Wrappers.<CompanyProject>query().lambda()
                    .eq(CompanyProject::getCompanyId, id)
            );
            companySewageMapper.delete(
                Wrappers.<CompanySewage>query().lambda()
                    .eq(CompanySewage::getCompanyId, id)
            );
            companySewageLicenseMapper.delete(
                Wrappers.<CompanySewageLicense>query().lambda()
                    .eq(CompanySewageLicense::getCompanyId, id)
            );
            companyUsewaterRecordMapper.delete(
                Wrappers.<CompanyUsewaterRecord>query().lambda()
                    .eq(CompanyUsewaterRecord::getCompanyId, id)
            );
            companyWaterBalanceMapper.delete(
                Wrappers.<CompanyWaterBalance>query().lambda()
                    .eq(CompanyWaterBalance::getCompanyId, id)
            );
            drainDeviceRelationMapper.delete(
                Wrappers.<DrainDeviceRelation>query().lambda()
                    .eq(DrainDeviceRelation::getRelationType, DeviceRelationTypeEnum.COMPANY.getCode())
                    .eq(DrainDeviceRelation::getTargetId, id)
            );

            //删除巡检关联数据
            PatrolCompany patrolCompany = patrolCompanyMapper.selectOne(
                Wrappers.<PatrolCompany>query().lambda()
                    .eq(PatrolCompany::getDelFlag, DelFlagEnum.OK.getCode())
                    .eq(PatrolCompany::getCompanyId, id)
            );
            if (patrolCompany == null) {
                continue;
            }
            // 删除巡检公司
            patrolCompanyMapper.deleteById(patrolCompany.getId());
            // 删除巡检人员
            patrolStaffMapper.delete(
                Wrappers.<PatrolStaff>query().lambda()
                    .eq(PatrolStaff::getPatrolCompanyId, patrolCompany.getId())
            );
            // 删除巡检计划
            patrolPlanMapper.delete(
                Wrappers.<PatrolPlan>query().lambda()
                    .eq(PatrolPlan::getCompanyId, patrolCompany.getId())
            );
            patrolPlanPointMapper.delete(
                Wrappers.<PatrolPlanPoint>query().lambda()
                    .eq(PatrolPlanPoint::getCompanyId, patrolCompany.getId())
            );
            // 删除巡检任务
            patrolTaskMapper.delete(
                Wrappers.<PatrolTask>query().lambda()
                    .eq(PatrolTask::getCompanyId, patrolCompany.getId())
            );
            patrolTaskPointMapper.delete(
                Wrappers.<PatrolTaskPoint>query().lambda()
                    .eq(PatrolTaskPoint::getCompanyId, patrolCompany.getId())
            );

        }
        return removeByIds(ids);
    }

    @Override
    public List<CompanyAllVo> all() {
        //企业筛选
        LambdaQueryWrapper<Company> lqw = Wrappers.lambdaQuery();
        Long loginUserCompanyId = userManager.getLoginUserCompanyId();
        lqw.eq(loginUserCompanyId != null, Company::getId, loginUserCompanyId);
        return baseMapper.selectList(lqw)
            .stream().map(company -> {
                CompanyAllVo companyAllVo = new CompanyAllVo();
                BeanUtil.copyProperties(company, companyAllVo, true);
                return companyAllVo;
            }).collect(Collectors.toList());
    }

    @Override
    public CompanyGradedVo hbsInfo(Long id) {
        CompanyGradedVo companyGradedVo = companyGradedMapper.selectVoOne(Wrappers.<CompanyGraded>query().lambda()
                .eq(CompanyGraded::getDelFlag, DelFlagEnum.OK.getCode())
                .eq(CompanyGraded::getCompanyId, id)
                .eq(CompanyGraded::getIsHistroy, 0),//最新记录
            CompanyGradedVo.class
        );
        return companyGradedVo;
    }

    /**
     * 获取企业环保码信息
     *
     * @param id
     * @return
     */
//    public AjaxResult<String> hbsInfo(Long id) {
//
//        Company company = this.baseMapper.selectById(id);
//
//        if (company == null) {
//            return AjaxResult.error("无对应企业", null);
//        }
//
//        if (StringUtils.isBlank(company.getCompanyCreditCode())) {
//            return AjaxResult.success("ok", "无");
//        }
//
//        Long temptime = System.currentTimeMillis() / 1000;
//        String pattrn = "yyyy-MM-dd";
//        Calendar instance = Calendar.getInstance();
//        Map<String, Object> paramMap = new HashMap<>();
//        paramMap.put("dsKeys", epcConfig.getDsKeys());
//        paramMap.put("organization_code", company.getCompanyCreditCode());//企业信用码
//        paramMap.put("temptime", temptime);//时间戳
//        paramMap.put("start_time", DateUtil.format(instance.getTime(), pattrn));//查询开始时间
//        paramMap.put("end_time", DateUtil.format(instance.getTime(), pattrn));//查询截止时间
//        paramMap.put("page", 1);//分页数量
//        paramMap.put("pagesize", 1);//分页条数
//
//        String url = epcConfig.getServerUrl() + epcConfig.getEpcUrl();
//
//        String post;
//        try {
//            post = HttpUtil.post(url, paramMap);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return AjaxResult.success("ok", "无");
//        }
//
//        EpcListResult epcHttpResult = JsonUtils.parseObject(post, EpcListResult.class);
//        //正常
//        if (epcHttpResult.getRet().equals(200)) {
//            EpcPageListDto epcPageListDto = epcHttpResult.getData();
//            List<EpcCompanyDto> list = epcPageListDto.getList();
//            if (list == null || list.isEmpty()) {
//                return AjaxResult.success("ok", "无");
//            }
//
//            String environmental_code_name = list.get(0).getEnvironmental_code_name();
//            return AjaxResult.success("ok", environmental_code_name);
//
//        } else {
//            return AjaxResult.success("ok", "无");
//        }
//
//    }

    @Override
    public List<CompanyAreaVo> getAllArea() {
        LambdaQueryWrapper<CompanyArea> lqw = Wrappers.lambdaQuery();
        List<CompanyAreaVo> companyAreas = companyAreaMapper.selectVoList(lqw, CompanyAreaVo.class);
        for(CompanyAreaVo v : companyAreas){
            try {
                JSONArray jsonArray = new JSONArray(v.getAreaRange());
                double[][] array = new double[jsonArray.length()][2];

                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONArray innerArray = jsonArray.getJSONArray(i);
                    array[i][0] = innerArray.getDouble(0);
                    array[i][1] = innerArray.getDouble(1);
                }
                v.setItem(array);

                // 打印转换后的数组
//                for (double[] item : array) {
//                    System.out.println("[" + item[0] + ", " + item[1] + "]");
//                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return companyAreas;
    }

    @Override
    public List<CompanyAreaVo> getAreaNameAll() {
        return companyAreaMapper.getAreaNameAll();
    }
}
