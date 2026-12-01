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


}
