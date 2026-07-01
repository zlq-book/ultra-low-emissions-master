package com.park.activiti.config;

import com.park.common.constant.FlowConstants;
import org.activiti.api.task.model.Task;
import org.activiti.bpmn.model.FormProperty;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author: WenWeiJing
 * @Date: 2022/3/21
 */
public class FlowConfig {

    /**
     * 流程1form表单
     */
    public static Map<String, TaskNodeConfig>  flowOneForm = new HashMap<>(30);

    /**
     * 流程2form表单
     */
    public static Map<String, TaskNodeConfig>  flowTwoForm = new HashMap<>(30);


    /**
     * 流程3form表单
     */
    public static Map<String, TaskNodeConfig>  flowThreeForm = new HashMap<>(30);

    static {
        initFlowOneForm();
        initFlowThreeForm();
        initFlowTwoForm();
    }

    /**
     * 初始化流程1表单
     */
    static void initFlowOneForm(){


        /***********园区管委会负责人审核表单*********/
        FormProperty fafodp1 = new FormProperty();
        fafodp1.setId("fafodp1");
        fafodp1.setName("指派企业或部门负责人@#fafodp-!false-!false-!n-!n-!true-!fafodp2,fafodp4-!n-!true-!false-!true");
        fafodp1.setType("select@#companyOrDept");

        FormProperty fafodp2 = new FormProperty();
        fafodp2.setId("fafodp2");
        fafodp2.setName("指派企业负责人@#fafodp-!true-!false-!n-!n-!true-!n-!n-!false-!true-!true");
        fafodp2.setType("select@#getCompany");

        FormProperty fafodp3 = new FormProperty();
        fafodp3.setId("fafodp3");
        fafodp3.setName("指派部门负责人@#fafodp-!true-!true-!n-!n-!true-!n-!n-!false-!true-!true");
        fafodp3.setType("select@#getDept");

        FormProperty fafodp4 = new FormProperty();
        fafodp4.setId("fafodp4");
        fafodp4.setName("整改截止日期@#fafodp-!n-!n-!n-!n-!true-!n-!n-!n-!true-!true");
        fafodp4.setDatePattern("yyyy-MM-dd");
        fafodp4.setType("date");
        flowOneForm.put("FO_PARK_MAGE_AUDIT", new TaskNodeConfig("园区管委会负责人审核",Arrays.asList(fafodp1,fafodp2,fafodp3,fafodp4)) );
        /***********园区管委会负责人审核表单*********/


        /***********企业分配执行人表单*********/
        FormProperty ffae1 = new FormProperty();
        ffae1.setId("ffae1");
        ffae1.setName("分配整改人员@#ffae-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        ffae1.setType("select@#getCompanyMember");
        flowOneForm.put("FO_FIRM_ASSIGN_EXECUTOR", new TaskNodeConfig("企业分配执行人",Arrays.asList(ffae1)));
        /***********企业分配执行人表单*********/



        /***********企业整改情况反馈表单*********/
        FormProperty fmf1 = new FormProperty();
        fmf1.setId("fmf1");
        fmf1.setName("反馈结果@#fmf-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        fmf1.setType("textarea");

        FormProperty fmf2 = new FormProperty();
        fmf2.setId("fmf2");
        fmf2.setName("上传文件@#fmf-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        fmf2.setType("file");
        flowOneForm.put("FO_MEND_FEEDBACK", new TaskNodeConfig("企业整改情况反馈",Arrays.asList(fmf1,fmf2)));
        /***********企业整改情况反馈表单*********/



        /***********园区管委会负责人审核表单*********/
        FormProperty fpmaa1 = new FormProperty();
        fpmaa1.setId("fpmaa1");
        fpmaa1.setName("审核@#fpmaa-!n-!n-!n-!n-!true-!n-!通过,true;不通过,false-!n-!false-!true");
        fpmaa1.setType("radio");

        FormProperty fpmaa2 = new FormProperty();
        fpmaa2.setId("fpmaa2");
        fpmaa2.setName("审核意见@#fpmaa-!n-!n-!n-!n-!true-!n-!n-!n-!false-!false");
        fpmaa2.setType("textarea");
        flowOneForm.put("FO_PARK_MAGE_AGAIN_AUDIT", new TaskNodeConfig("园区管委会负责人审核",Arrays.asList(fpmaa1,fpmaa2)));
        /***********园区管委会负责人审核表单*********/


        /***********指派企业或通知环保所负责人表单*********/
        FormProperty fafohp1 = new FormProperty();
        fafohp1.setId("fafohp1");
        fafohp1.setName("指派企业或者通知环保所负责人@#fafohp-!false-!false-!n-!n-!true-!fafohp2,fafohp3-!n-!true-!false-!true");
        fafohp1.setType("select@#companyOrHbs");

        FormProperty fafohp2 = new FormProperty();
        fafohp2.setId("fafohp2");
        fafohp2.setName("指派企业@#fafohp-!true-!false-!n-!n-!true-!n-!n-!false-!true-!true");
        fafohp2.setType("select@#getCompany");

        FormProperty fafohp3 = new FormProperty();
        fafohp3.setId("fafohp3");
        fafohp3.setName("整改截止日期@#fafohp-!n-!n-!n-!n-!true-!n-!n-!n-!true-!true");
        fafohp3.setDatePattern("yyyy-MM-dd");
        fafohp3.setType("date");
        flowOneForm.put("FO_ASSIGN_FIRM_OR_HBS_PRINCIPAL", new TaskNodeConfig("指派企业或通知环保所负责人",Arrays.asList(fafohp1,fafohp2,fafohp3)));
        /***********指派企业或通知环保所负责人表单*********/


        /***********环保所负责人分配执行人表单*********/
        FormProperty fae1 = new FormProperty();
        fae1.setId("fae1");
        fae1.setName("分配执法人员@#fae-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        fae1.setType("select@#getHbsMember");
        flowOneForm.put("FO_ASSIGN_EXECUTOR", new TaskNodeConfig("环保所负责人分配执行人",Arrays.asList(fae1)));
        /***********环保所负责人分配执行人表单*********/


        /***********环保所现场执法反馈表单*********/
        FormProperty fef1 = new FormProperty();
        fef1.setId("fef1");
        fef1.setName("反馈结果@#fef-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        fef1.setType("textarea");

        FormProperty fef2 = new FormProperty();
        fef2.setId("fef2");
        fef2.setName("上传文件@#fef-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        fef2.setType("file");
        flowOneForm.put("FO_EXECUTE_FEEDBACK", new TaskNodeConfig("环保所现场执法反馈",Arrays.asList(fef1,fef2)));
        /***********环保所现场执法反馈表单*********/


        /***********部门分配执行人表单*********/
        FormProperty fcde = new FormProperty();
        fcde.setId("fcde");
        fcde.setName("分配处置人员@#fcde-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        fcde.setType("select@#getDeptMember");
        flowOneForm.put("FO_C_DEPT_EXECUTOR", new TaskNodeConfig("部门分配执行人",Arrays.asList(fcde)));
        /***********部门分配执行人表单*********/


        /***********现场排查结果反馈表单*********/
        FormProperty fsrf1 = new FormProperty();
        fsrf1.setId("fsrf1");
        fsrf1.setName("反馈结果@#fsrf-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        fsrf1.setType("textarea");

        FormProperty fsrf2 = new FormProperty();
        fsrf2.setId("fsrf2");
        fsrf2.setName("上传文件@#fsrf-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        fsrf2.setType("file");
        flowOneForm.put("FO_SCENE_RESULT_FEEDBACK", new TaskNodeConfig("现场排查结果反馈",Arrays.asList(fsrf1,fsrf2)));
        /***********现场排查结果反馈表单*********/
    }

    /**
     * 初始化流程2表单
     */
    static void  initFlowTwoForm(){

        /***********生态办安排处置人员表单*********/
        FormProperty feae1 = new FormProperty();
        feae1.setId("feae1");
        feae1.setName("安排处置人员@#fhae-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        feae1.setType("select@#getEodMember");

        flowTwoForm.put("FT_EOD_ALLOT_EXECUTOR", new TaskNodeConfig("生态办安排处置人员",Arrays.asList(feae1)));
        /***********生态办安排处置人员表单*********/


        /***********生态办处置结果反馈*********/
        FormProperty fef1 = new FormProperty();
        fef1.setId("fef1");
        fef1.setName("反馈结果@#fef-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        fef1.setType("textarea");

        FormProperty fef2 = new FormProperty();
        fef2.setId("fef2");
        fef2.setName("上传文件@#fef-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        fef2.setType("file");
        flowTwoForm.put("FT_EOD_FEEDBACK", new TaskNodeConfig("生态办处置结果反馈",Arrays.asList(fef1,fef2)));
        /***********生态办处置结果反馈*********/


        /***********生态办负责人审核*********/
        FormProperty fea1 = new FormProperty();
        fea1.setId("fea1");
        fea1.setName("审核@#fea-!n-!n-!n-!n-!true-!n-!通过,true;不通过,false-!n-!false-!true");
        fea1.setType("radio");

        FormProperty fea2 = new FormProperty();
        fea2.setId("fea2");
        fea2.setName("审核意见@#fea-!n-!n-!n-!n-!true-!n-!n-!n-!false-!false");
        fea2.setType("textarea");
        flowTwoForm.put("FT_EOD_AUDIT", new TaskNodeConfig("生态办负责人审核",Arrays.asList(fea1,fea2)));
        /***********生态办负责人审核*********/


        /***********环保所安排处置人员*********/
        FormProperty fhae1 = new FormProperty();
        fhae1.setId("fhae1");
        fhae1.setName("安排处置人员@#fhae-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        fhae1.setType("select@#getHbsMember");

        flowTwoForm.put("FT_HBS_ALLOT_EXECUTOR", new TaskNodeConfig("环保所安排处置人员",Arrays.asList(fhae1)));
        /***********环保所安排处置人员*********/

        /***********环保所处置结果反馈*********/
        FormProperty fhf1 = new FormProperty();
        fhf1.setId("fhf1");
        fhf1.setName("反馈结果@#fhf-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        fhf1.setType("textarea");

        FormProperty fhf2 = new FormProperty();
        fhf2.setId("fhf2");
        fhf2.setName("上传文件@#fhf-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        fhf2.setType("file");
        flowTwoForm.put("FT_HBS_FEEDBACK", new TaskNodeConfig("环保所处置结果反馈",Arrays.asList(fhf1,fhf2)));
        /***********环保所处置结果反馈*********/


        /***********环保所负责人审核*********/
        FormProperty fha1 = new FormProperty();
        fha1.setId("fha1");
        fha1.setName("审核@#fha-!n-!n-!n-!n-!true-!n-!通过,true;不通过,false-!n-!false-!true");
        fha1.setType("radio");

        FormProperty fha2 = new FormProperty();
        fha2.setId("fha2");
        fha2.setName("审核意见@#fha-!n-!n-!n-!n-!true-!n-!n-!n-!false-!false");
        fha2.setType("textarea");
        flowTwoForm.put("FO_HBS_AUDIT", new TaskNodeConfig("环保所负责人审核",Arrays.asList(fha1,fha2)));
        /***********环保所负责人审核*********/

    }


    /**
     * 初始化流程3表单
     */
    static void  initFlowThreeForm(){

        /***********生态办安排处置人员表单*********/
        FormProperty feaet1 = new FormProperty();
        feaet1.setId("feaet1");
        feaet1.setName("安排处置人员@#feaet-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        feaet1.setType("select@#getEodMember");

        flowThreeForm.put("FTR_EOD_ALLOT_EXECUTOR", new TaskNodeConfig("生态办安排处置人员",Arrays.asList(feaet1)));
        /***********生态办安排处置人员表单*********/

        /***********生态办处置结果反馈*********/
        FormProperty feft1 = new FormProperty();
        feft1.setId("feft1");
        feft1.setName("反馈结果@#feft-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        feft1.setType("textarea");

        FormProperty feft2 = new FormProperty();
        feft2.setId("feft2");
        feft2.setName("上传文件@#feft-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        feft2.setType("file");
        flowThreeForm.put("FTR_EOD_FEEDBACK", new TaskNodeConfig("生态办处置结果反馈",Arrays.asList(feft1,feft2)));
        /***********生态办处置结果反馈*********/


        /***********生态办负责人审核表单*********/
        FormProperty feat1 = new FormProperty();
        feat1.setId("feat1");
        feat1.setName("审核@#feat-!n-!n-!n-!n-!true-!n-!通过,true;不通过,false-!n-!false-!true");
        feat1.setType("radio");

        FormProperty feat2 = new FormProperty();
        feat2.setId("feat2");
        feat2.setName("审核意见@#feat-!n-!n-!n-!n-!true-!n-!n-!n-!false-!false");
        feat2.setType("textarea");
        flowThreeForm.put("FTR_EOD_AUDIT", new TaskNodeConfig("生态办负责人审核",Arrays.asList(feat1,feat2)));
        /***********生态办负责人审核表单*********/


        /***********村建站安排处置人员*********/
        FormProperty fvaet1 = new FormProperty();
        fvaet1.setId("fvaet1");
        fvaet1.setName("安排处置人员@#fvaet-!true-!false-!n-!n-!true-!n-!n-!false-!false-!true");
        fvaet1.setType("select@#getVcdMember");

        flowThreeForm.put("FTR_VCD_ALLOT_EXECUTOR", new TaskNodeConfig("村建站安排处置人员",Arrays.asList(fvaet1)));
        /***********村建站安排处置人员*********/

        /***********村建站处置结果反馈*********/
        FormProperty fvft1 = new FormProperty();
        fvft1.setId("fvft1");
        fvft1.setName("反馈结果@#fvft-!n-!n-!n-!n-!true-!n-!n-!n-!false-!true");
        fvft1.setType("textarea");

        FormProperty fvft2 = new FormProperty();
        fvft2.setId("fvft2");
        fvft2.setName("上传文件@#fvft-!n-!n-!true-!true-!true-!n-!n-!n-!false-!false");
        fvft2.setType("file");
        flowThreeForm.put("FTR_VCD_FEEDBACK", new TaskNodeConfig("村建站处置结果反馈",Arrays.asList(fvft1,fvft2)));
        /***********村建站处置结果反馈*********/


        /***********村建站负责人审核*********/
        FormProperty fvat1 = new FormProperty();
        fvat1.setId("fvat1");
        fvat1.setName("审核@#fvat-!n-!n-!n-!n-!true-!n-!通过,true;不通过,false-!n-!false-!true");
        fvat1.setType("radio");

        FormProperty fvat2 = new FormProperty();
        fvat2.setId("fvat2");
        fvat2.setName("审核意见@#fvat-!n-!n-!n-!n-!true-!n-!n-!n-!false-!false");
        fvat2.setType("textarea");
        flowThreeForm.put("FTR_VCD_AUDIT", new TaskNodeConfig("村建站负责人审核",Arrays.asList(fvat1,fvat2)));
        /***********村建站负责人审核*********/

    }


    /**
     * 根据任务对象获取任务节点名称
     * @param task
     * @return
     */
    public  static String getTaskName(Task task){
        String processDefinitionId = task.getProcessDefinitionId();
        String nodeName;
        if(processDefinitionId.contains(FlowConstants.FLOW_ONE_ID)){
             nodeName = flowOneForm.get(task.getFormKey()).getNodeName();
        }else if(processDefinitionId.contains(FlowConstants.FLOW_TWO_ID)){
             nodeName = flowTwoForm.get(task.getFormKey()).getNodeName();
        }else{
             nodeName = flowThreeForm.get(task.getFormKey()).getNodeName();
        }
        if(nodeName.contains("生态办")){
            nodeName=nodeName.replace("生态办","环保办");
        }
        if(nodeName.contains("环保所")){
            nodeName=nodeName.replace("环保所","环境所");
        }

        return nodeName;
    }


    /**
     * 获取节点配置
     * @param task
     * @return
     */
    public static TaskNodeConfig getNodeConfig(Task task){
        String processDefinitionId = task.getProcessDefinitionId();
        if(processDefinitionId.contains(FlowConstants.FLOW_ONE_ID)){
            return flowOneForm.get(task.getFormKey());
        }else if(processDefinitionId.contains(FlowConstants.FLOW_TWO_ID)){
            return flowTwoForm.get(task.getFormKey());
        }else{
            return flowThreeForm.get(task.getFormKey());
        }
    }
}
