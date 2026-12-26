package com.nrmyw.hud_data_event_lib.share;

import android.content.Context;
import android.text.TextUtils;


import java.util.List;

class HudDataEventShare extends BaseShare {
    public HudDataEventShare(Context context) {
        super(context);
    }
    public HudDataEventShare() {
      this(null);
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
            if(!HudDataShareUtil.getInstance().checkSnCode(nowSnCode)){
                return;
            }
            putString(versionKey+mac,nowSnCode);

    }



}
