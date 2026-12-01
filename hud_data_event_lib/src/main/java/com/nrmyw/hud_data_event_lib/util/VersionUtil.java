package com.nrmyw.hud_data_event_lib.util;

import android.text.TextUtils;
import android.util.Log;

import com.nrmyw.hud_data_event_lib.type.VersionCompareType;

public class VersionUtil {

    public static VersionCompareType compare(String v1, String v2) {
        if(TextUtils.isEmpty(v1)){
            //当前没版本
            return VersionCompareType.NONE_NOW_VERSION;
        }
        if(TextUtils.isEmpty(v2)){
            //不需要升级
            return VersionCompareType.NONE_UPGRADE_VERSION;
        }
        String[] v1s = v1.split("\\.");
        String[] v2s = v2.split("\\.");
        try {
            int len = Math.max(v1s.length, v2s.length);
            if(len==0){
                int i1=Integer.valueOf(v1);
                int i2=Integer.valueOf(v2);
                if (i1 != i2){
                    return i1 > i2 ? VersionCompareType.NO_NEED: VersionCompareType.FORCED_UPGRADE;
                }
            }else {
                for (int i = 0; i < len; i++)
                {
                    int i1 = i < v1s.length ? Integer.valueOf(v1s[i]) : 0;
                    int i2 = i < v2s.length ? Integer.valueOf(v2s[i]) : 0;

                    if (i1 != i2){
                        if(i<len-1){
                            return i1 > i2 ? VersionCompareType.NO_NEED: VersionCompareType.FORCED_UPGRADE;
                        }else {
                            return i1 > i2 ? VersionCompareType.NO_NEED: VersionCompareType.NEED_UPGRADE;
                        }
                    }

                }
            }
            return VersionCompareType.SAME;
        } catch (Exception e) {
           return VersionCompareType.ERR_HAVE_STRING;
        }
    }

    public static String getHightVersion(String v1, String v2){
        if(TextUtils.isEmpty(v1)){
            //当前没版本
            return v2;
        }
        if(TextUtils.isEmpty(v2)){
            //不需要升级
            return v1;
        }
        String[] v1s = v1.split("\\.");
        String[] v2s = v2.split("\\.");
        try {
            int len = Math.max(v1s.length, v2s.length);
            if(len==0){
                int i1=Integer.valueOf(v1);
                int i2=Integer.valueOf(v2);
                if (i1 != i2){
                    return i1 > i2 ? v1: v2;
                }
            }else {
                for (int i = 0; i < len; i++)
                {
                    int i1 = i < v1s.length ? Integer.valueOf(v1s[i]) : 0;
                    int i2 = i < v2s.length ? Integer.valueOf(v2s[i]) : 0;

                    if (i1 != i2){
                        return i1 > i2 ? v1: v2;
                    }

                }
            }
            return v1;
        } catch (Exception e) {
            return v1;
        }
    }
}
