package com.nrmyw.hud_data_event_lib.share;

import android.content.Context;
import android.text.TextUtils;

import com.nrmyw.hud_data_event_lib.bean.VersionShareBean;

import java.util.List;

class HudDataEventShare extends BaseShare {
    public HudDataEventShare(Context context) {
        super(context);
    }
    private final String versionKey="Hud_Version_Key_";
    private final String snCodeKey="Hud_sn_code_Key_";


    public String getVersionCode(String mac){
        if(TextUtils.isEmpty(mac)){
            return "";
        }
        String shareStr=getString(versionKey+mac);
        return shareStr;

    }


    public void putVersionCode(String mac,String nowVersion){
        if(TextUtils.isEmpty(nowVersion)||TextUtils.isEmpty(mac)){
            return;
        }
        if(List.of(HudVersionConfig.canNotUseVersions).contains(nowVersion)){
             return;
        }
        putString(versionKey+mac,nowVersion);
    }



    public String getSnCode(String mac){
        if(TextUtils.isEmpty(mac)){
            return "";
        }
        String shareStr=getString(snCodeKey+mac);
        return shareStr;

    }


    public void putSnCode(String mac,String nowSnCode){

            if(TextUtils.isEmpty(mac)){
                return ;
            }
            if(!checkSnCodeIsOk(nowSnCode)){
                return;
            }
            putString(versionKey+mac,nowSnCode);

    }

    public boolean checkSnCodeIsOk(String nowSnCode){
        try {
            if(TextUtils.isEmpty(nowSnCode)){
                return false;
            }
            if(nowSnCode.length()!=10){
                return false;
            }
            int index=nowSnCode.indexOf(HudSnConfig.defSnMustHave);
            if(index!=0){
                return false;
            }
            String numbStr=nowSnCode.substring(5);
            int numb=Integer.valueOf(numbStr);
            if(numb==0){
                return false;
            }
            return true;
        }catch (Exception e){
            return false;
        }

    }
}
