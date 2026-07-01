package com.park.activiti.uitil;

/**
 * @Author: WenWeiJing
 * @Date: 2022/4/19
 */
public class HandleStateUtil {

    /**
     * 转化流程状态
     * @param handleState
     * @return
     */
    public static String converState(Long handleState){

        if(handleState==1){
            return "待处置";
        }else if(handleState==7){
            return "已处置";
        }else if(handleState==8){
            return "已忽略";
        }else{
            return "处置中";
        }

    }
}
