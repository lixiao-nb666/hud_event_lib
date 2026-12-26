package com.nrmyw.hud_data_event_lib.share;

import android.content.Context;
import android.text.TextUtils;

public class HudDataShareUtil {

    private static HudDataShareUtil hudDataShareUtil;
    private String nowMac;
    private String updateVersion;
    private HudDataEventShare share;
    private HudDataShareUtil(){}

    public static HudDataShareUtil getInstance(){
        if(null==hudDataShareUtil){
            synchronized (HudDataEventShare.class){
                if(null==hudDataShareUtil){
                    hudDataShareUtil=new HudDataShareUtil();
                }
            }
        }
        return hudDataShareUtil;
    }

    public void init(Context context){
        share=new HudDataEventShare(context);
    }

    public void close(){
        share=null;
    }

    public void setNowMac(String setMac){
        this.nowMac=setMac;
    }

    public void setOtaVersion(String updateVersion){
        this.updateVersion=updateVersion;
    }

    public void updateOk(){
        if(null==share){
            return;
        }
        share.putVersionCode(nowMac,updateVersion);
    }

    public String getShareVersion(){
        if(null==share){
            return "";
        }

        return share.getVersionCode(nowMac);
    }
    public void shareSnCode(String snCode){
        if(null==share){
            return;
        }
        share.putSnCode(nowMac,snCode);
    }
    public String getSnCode(){
        if(null==share){
            return "";
        }
        return share.getSnCode(nowMac);
    }

    public boolean checkSnCode(String snCode){
        return share.checkSnCodeIsOk(snCode);
    }


}
