package com.nrmyw.hud_data_event_lib;

import android.graphics.Bitmap;


import com.nrmyw.hud_data_lib.bean.HudLaneCountBean;
import com.nrmyw.hud_data_lib.bean.HudLaneHiPassCountBean;
import com.nrmyw.hud_data_lib.type.HudCmdType;
import com.nrmyw.hud_data_lib.type.display.HudSetDisplayDirectionType;
import com.nrmyw.hud_data_lib.type.function.HudFunctionType;
import com.nrmyw.hud_data_lib.type.image.HudImageType;
import com.nrmyw.hud_data_lib.type.lane.HudNowLaneStrType;
import com.nrmyw.hud_data_lib.type.notification.HudNotificationIconType;
import com.nrmyw.hud_data_lib.type.reach.HudReachType;
import com.nrmyw.hud_data_lib.type.set.HudGpsStatuType;


import com.nrmyw.hud_data_lib.type.show_model.HudShowModel;
import com.nrmyw.hud_data_lib.type.speed.HudSpeedingShowBJType;
import com.nrmyw.hud_data_lib.type.speed.HudSpeedingTextType;
import com.nrmyw.hud_data_lib.type.speed.SpeedType;
import com.nrmyw.hud_data_lib.type.turn.HudTurnBjType;
import com.nrmyw.hud_data_lib.type.turn.HudTurnType;
import com.nrmyw.hud_data_lib.type.type.HudStatuType;

import com.nrmyw.hud_data_lib.type.ui.HudUiType;
import com.nrmyw.hud_data_lib.type.warningproint.HudWarningPointType;
import com.nrmyw.hud_data_lib.type.yellow_statu.HudYellowStatuBjType;

import java.security.PublicKey;

public interface HudEventImp {


    public  void sendBytes(byte[]bytes);

    public void sendTime();


    public void sendNowSpeed(int nowSpeed);

    public void sendNowSpeed(int nowSpeed,int limitedSpeed1 ,int limitedSpeed2);

    public void sendNowSpeed(int nowSpeed, SpeedType speedType);


    public void sendSpeeding(HudSpeedingTextType textColorStyle, HudSpeedingShowBJType speedingShowBJType);


    public void sendIntervalSpeed(int intervalSpeed,int interval ,int averageSpeed,int timeHours,int timeMin);

    public void hideIntervalSpeed();

    public void sendWarningPointLimitedSpeed(int limitedSpeed1 ,int limitedSpeed2);

    public void sendWarningPoint(HudWarningPointType type1	, int distance1);

    public void sendWarningPoint(HudWarningPointType type1	,int distance1,HudWarningPointType type2,int distance2);

    public void sendBigWarningPoint(HudWarningPointType type1	, int distance1);

    public void hideBigWarningPoint();

    public void hideWarningPoint();

    public void hideAllWarningPoint();

    public void setWarningPointPass(HudStatuType statuType1,HudStatuType statuType2,HudStatuType statuType3);
    public void hideWarningPointPass();

    public void sendWarningPoint1TitleStr(String str);

    public void sendWarningPoint1BodyStr(String str);

    public void sendWarningPoint2TitleStr(String str);

    public void sendWarningPoint2BodyStr(String str);


    public void sendReachInfo(int distance	, int hours, int	minutes, HudReachType reachType);

//    public void sendReachInfo(int distance	, int hours, int	minutes	, HudTimeType type);

    public void sendReachInfo(String reachInfoStr);

    public void hideReach();

    public void sendLaneHide();

    public void sendLaneInformation(HudLaneCountBean laneCountBean);

    public void sendLaneInformationShowInMiddle(HudLaneCountBean laneCountBean);

    public void sendLaneHiPass(HudLaneHiPassCountBean laneHiPassCountBean);


    public void sendTurnLaneHide();

    public void sendTurnLaneInformation(HudLaneCountBean laneCountBean);

    public void sendTurnLaneInformationShowInMiddle(HudLaneCountBean laneCountBean);

    public void sendTurnLaneHiPass(HudLaneHiPassCountBean laneHiPassCountBean);

    public void sendTurnType(HudTurnType type1	, int distance1);
    public void sendTurnType(HudTurnType type1	, int distance1,HudTurnType type2	, int distance2);

    public void sendNewTurnType(HudTurnType type1	, int distance1);

    public void sendNewTurnType(HudTurnType type1	, int distance1,HudTurnType type2	, int distance2);

    public void hideTurnType();

    public void showBigTurnType();

    public void hideBigTurnType();

    public void showTurnMsgKorean();

    public void hideTurnMsgKorean();

    public void setTurnBj(HudTurnBjType turnBj);

    public void sendNextLaneName(String laneName);

    public void sendNowLaneStr(HudNowLaneStrType nowLaneStrType, String laneName);



    public void sendGpsStatu(HudGpsStatuType gpsStatuType);

    public void setGpsSpeed(int gpsSpeed);
    public void queGpsSpeed();

    public void sendBrightnessAuto();

    public void sendBrightnessHand(int v);

    public void sendBrightnessHandDebug(int v);
    public void queBrightness();

    public void queSN();

    public void rewriteSN(String sn);

    public void queDeviceVersion();

    public void setSound(int v);

    public void queSound();

    public void sendImage(Bitmap bitmap);

    public void sendImage(Bitmap bitmap, HudImageType hudImageType);

    public void showImage();

    public void hideImage( );

    public void hideProgressBar();

    public void setTitleYellowStatu(HudYellowStatuBjType hudYellowStatuBjType);

    public void setWarningPointYellowStatu(HudYellowStatuBjType hudYellowStatuBjType1,HudYellowStatuBjType hudYellowStatuBjType2);


    public void hideYellowStatu();
    public void sendYellowStatuStr(String yellowStatuStr);

    public void iconFlicherOpen();

    public void iconFlicherClose();

    public void factorySet();

    public void reboot();

    public void setOtaMustHaveFilePermission(String otaFilePath,String versionCode);

    public void deviceSoundOpen();

    public void deviceSoundClose();

    public void queDeviceSound();

    public void daylightingStatuOpen();

    public void daylightingStatuClose();



    public void setBleName(String bleName);

    public void setTwsName(String twsName);

    public void setUiType(HudUiType uiType);

    public void initDisplayRect();

    public void setDisplayRect(HudSetDisplayDirectionType setDisplayDirectionType,int value);

    public void setLuminancePercent(int lowV,int hightV);

    public void setLuminanceTestMode(int luminanceMold,int luminanceV);
    public void notifictionMsg(String notifictionStr1,int interval1);


    public void notifictionMsg(String notifictionStr1,int interval1,String notifictionStr2,int interval2);

    public void notifictionMsgHide();

    public void notifictionIcon(HudNotificationIconType iconType1,HudNotificationIconType iconType2);

    public void notifictionIconHide();

    public void notifictionHide();

    public void clearNavi();

    public void hideSpeed();
    public void clearAll();

    public void changeShowModel(HudShowModel hudShowModel,String titleStr);


    public void openOrCloseTranslationUi(HudStatuType statuType);
    public void sendTranslationAtoBName(String aAndBStr);
    public void sendTranslationing(String str);
    public void sendTranslationingResult(String str);
    public void sendTranslationed(String str);
    public void sendTranslationedResult(String str);

    public void sendHintLastStr(String str);

    public void sendHintStr(String str);

    public void sendHudHintLastStr(String str);

    public void sendHudHintStr(String str);

    public void sendHintBarStr(String hintBarStr);

    public void functionSelect(HudFunctionType nowType,HudFunctionType lastType,HudFunctionType nextType,String nowTypeStr);

    public void factoryTest();


    public void openOrCloseHotport(HudStatuType statuType);


    public void takePhoto();

    public void takeVideo(HudStatuType statuType);



}
