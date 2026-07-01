package com.park.common.utils;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import lombok.extern.slf4j.Slf4j;

/*
 * @Description:
 * @Date:  2022/5/5 - 18:16
 * @Author: park
 */
@Slf4j
public class ProcessUtil {

    public static String runProcess(String[] str) {
        InputStream in = null;
        try {
            Process pro = Runtime.getRuntime().exec(str);
            pro.waitFor();
            in = pro.getInputStream();
            BufferedReader read = new BufferedReader(new InputStreamReader(in));
            String result = read.readLine();
            log.debug("runProcess result -> {}", result);
            return result;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String runProcessA() {
        String[] str = new String[] { "kill", "-15", "1" };
        return runProcess(str);
    }

}
