package com.nrmyw.hud_data_event_lib.service;


import android.content.Intent;

import android.os.Handler;
import android.os.Message;
import android.util.Log;


import com.nrmyw.ble_event_lib.bean.BleSendImageEndInfoBean;
import com.nrmyw.ble_event_lib.bean.BleSendImageInfoBean;
import com.nrmyw.ble_event_lib.bean.BleSendImageStartInfoBean;
import com.nrmyw.ble_event_lib.config.NewBeeBleConfig;
import com.nrmyw.ble_event_lib.send.BleEventSubscriptionSubject;
import com.nrmyw.ble_event_lib.statu.BleStatu;
import com.nrmyw.ble_event_lib.statu.BleStatuEventObserver;
import com.nrmyw.ble_event_lib.statu.BleStatuEventSubscriptionSubject;

import com.nrmyw.hud_data_event_lib.base.BaseService;

import com.nrmyw.hud_data_event_lib.config.HudSetConfig;
import com.nrmyw.hud_data_event_lib.manager.image.HudImageManeger;
import com.nrmyw.hud_data_event_lib.manager.image.HudSendImageManager;
import com.nrmyw.hud_data_event_lib.manager.HudSendManager;
import com.nrmyw.hud_data_event_lib.manager.intervalspeed.HudIntervalSpeedManager;
import com.nrmyw.hud_data_event_lib.manager.intervalspeed.HudIntervalSpeedSendManager;
import com.nrmyw.hud_data_event_lib.manager.notifiction.HudNotifictionManager;
import com.nrmyw.hud_data_event_lib.manager.turn.HudSendTurnTypeManager;
import com.nrmyw.hud_data_event_lib.manager.time.HudTimeManager;

import com.nrmyw.hud_data_event_lib.share.HudDataShareUtil;
import com.nrmyw.hud_data_event_lib.util.HudCmdRetrunDataUtil;
import com.nrmyw.hud_data_event_lib.HudEvent;
import com.nrmyw.hud_data_lib.type.HudCmdType;
import com.nrmyw.hud_data_lib.type.image.HudImageShowType;

import java.util.Date;

public class HudEventService extends BaseService {

    private HudImageManeger.Listen imageListen=new HudImageManeger.Listen() {
        @Override
        public void nowCanShowImage() {
            handler.removeMessages(HudEventServiceMsgType.HIDE_IMAGE.ordinal());
        }

        @Override
        public void nowMustSetImageHide() {
            handler.removeMessages(HudEventServiceMsgType.HIDE_IMAGE.ordinal());
            handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_IMAGE.ordinal(),1000);
        }
    };

    private boolean isFirstSendTime;
    private HudTimeManager.Listen timeListen=new HudTimeManager.Listen() {
        @Override
        public void initTime() {
            isFirstSendTime=true;
            handler.removeMessages(HudEventServiceMsgType.SEND_TIME.ordinal());
            handler.sendEmptyMessage(HudEventServiceMsgType.SEND_TIME.ordinal());
        }
        @Override
        public void stopTime() {
            handler.removeMessages(HudEventServiceMsgType.SEND_TIME.ordinal());
        }
    };

    private HudIntervalSpeedManager.Listen intervalSpeedListen=new HudIntervalSpeedManager.Listen() {
        @Override
        public void nowIsShow() {
                handler.removeMessages(HudEventServiceMsgType.HIDE_IntervalSpeed.ordinal());
                handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_IntervalSpeed.ordinal(),HudSetConfig.getInstance().getHudSetBean().getHideIntervalSpeedTime());
        }

        @Override
        public void nowIsHide() {
                handler.removeMessages(HudEventServiceMsgType.HIDE_IntervalSpeed.ordinal());
                handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_IntervalSpeed.ordinal(),1555);
        }
    };
    private HudNotifictionManager.Listen notifictionListen =new HudNotifictionManager.Listen() {
        @Override
        public void nowIsShow() {
            handler.removeMessages(HudEventServiceMsgType.HIDE_NOTIFICTION.ordinal());
            handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_NOTIFICTION.ordinal(),HudSetConfig.getInstance().getHudSetBean().getHideIntervalSpeedTime());

        }

        @Override
        public void nowIsHide() {
            handler.removeMessages(HudEventServiceMsgType.HIDE_NOTIFICTION.ordinal());
            handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_NOTIFICTION.ordinal(),1555);
        }
    };






    private BleStatuEventObserver bleStatuEventObserver=new BleStatuEventObserver() {
        @Override
        public void sendBleStatu(BleStatu bleStatu, Object... objects) {
            try {
                switch (bleStatu){
                    case CONNECTING:
                        break;
                    case CONNECTED:
                        HudTimeManager.getInstance().setTimeStart(true);
                        try {
                            if(objects.length>0){
                                HudDataShareUtil.getInstance().setNowMac(objects[0].toString());

                            }
                        }catch (Exception e){
                        }
                        break;
                    case DISCONNECTED:
                        HudDataShareUtil.getInstance().setNowMac("");
                        HudTimeManager.getInstance().setTimeStart(false);
                        break;
                    case SEND_IMAGE_START:
//                    HudImageManeger.getInstance().setSendImageIsStart(true);
                        HudSendImageManager.getInstance().setIsSend(true);
                        doSendImageStartThing((BleSendImageStartInfoBean) objects[0]);
                        break;
                    case SEND_IMAGE_END:
                        doSendImageEndThing((BleSendImageEndInfoBean) objects[0]);
                        break;
                    case SEND_IMAGE_DATA_END:
                        HudSendImageManager.getInstance().setIsSend(false);
                        if(!HudImageManeger.getInstance().isImageCanShow()){
                            HudSendManager.getInstance().sendCmd(HudCmdType. SHOW_IMAGE, HudImageShowType.HIDE);
                        }
                        HudSendImageManager.getInstance().nowReSend();
                        //如果支持自动控制新旧转向图标需要设置
                        if(HudSetConfig.getInstance().isAutoChangerTrunTypeOldAndNew()){
                            HudSendTurnTypeManager.getInstance().setImageIsShow();
                        }
                        break;
                    case RUN_ERR:
                        break;
                    case SENDING_DATA:

                        break;
                    case RETRUN_BYTES:
                        byte[] retrunBytes= (byte[]) objects[0];
                        HudCmdRetrunDataUtil.doVue(retrunBytes);
                        break;
                    case SEND_IMAGE_ERR_ISRUN:
                        HudSendImageManager.getInstance().setReSendImage((BleSendImageInfoBean)objects[0]);
                        break;

                    case SEND_OTA_PROGRESS :
                        int progress= (int) objects[0];
                        if(progress==100){
                            HudDataShareUtil.getInstance().updateOk();
                        }
                        break;
                    case SEND_OTA_END:

                        HudDataShareUtil.getInstance().updateOk();
                        break;
                }
            }catch (Exception e){}

        }

        private void doSendImageStartThing(BleSendImageStartInfoBean startInfoBean){
            HudSendImageManager.getInstance().setImageType(startInfoBean    .getType());
//            byte[] startBytes= HudSendManager.getInstance().getAllByte(HudCmdType.READY_SEND_IMAGE,startInfoBean.getW(),startInfoBean.getH(),startInfoBean.getSize(), HudSendImageType.START,startInfoBean.getType());
//            BleEventSubscriptionSubject.getInstance().sendBytesIndexCmd(0,startBytes);



        }

        private void doSendImageEndThing(BleSendImageEndInfoBean endInfoBean){
//            byte[] endBytes=HudSendManager.getInstance().getAllByte(HudCmdType.READY_SEND_IMAGE,endInfoBean.getW(),endInfoBean.getH(),endInfoBean.getSize(), HudSendImageType.END,endInfoBean.getType());
//            BleEventSubscriptionSubject.getInstance().sendBytesIndexCmd(endInfoBean.getIndex(),endBytes);
            HudSendImageManager.getInstance().setImageType(endInfoBean.getType());
            if(endInfoBean.getType()==0&&endInfoBean.getIndex()>0) {
                if(HudImageManeger.getInstance().isImageCanShow()){
                    byte[] showBytes = HudSendManager.getInstance().getAllByte(HudCmdType.SHOW_IMAGE, HudImageShowType.SHOW);
                    BleEventSubscriptionSubject.getInstance().sendBytesIndexCmd(endInfoBean.getIndex(), showBytes);
                }
            }
        }
    };




    private Handler handler=new Handler(){
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            try {
                handler.removeMessages(msg.what);
                HudEventServiceMsgType msgType=HudEventServiceMsgType.values()[msg.what];
                switch (msgType){
                    case SEND_TIME:
                        if(!HudTimeManager.getInstance().getTimeIsStart()){
                            return;
                        }
                        getHudEvent().sendTime();
                        long nowTime=System.currentTimeMillis();
                        Date date = new Date(nowTime);
                        int needS=60-date.getSeconds();
                        if(isFirstSendTime){
                            isFirstSendTime=false;
                            if(needS>5){
                                needS=5;
                            }
                        }
                        handler.sendEmptyMessageDelayed(HudEventServiceMsgType.SEND_TIME.ordinal(),needS*1000);
                        break;
                    case HIDE_IMAGE:
                        if(HudImageManeger.getInstance().isImageCanShow()){
                            return;
                        }
                        Log.i("kaishiyincangtupian","kaishiyincangtupian");

                        if(HudImageManeger.getInstance().getHideNumb()>0){
                            HudSendImageManager.getInstance().hideImage();
                            handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_IMAGE.ordinal(),1000);
                        }
                        break;
                    case HIDE_IntervalSpeed:
                        if(HudIntervalSpeedManager.getInstance().getHideNumb()>0){
                            HudIntervalSpeedSendManager.getInstance().hideIntervalSpeed();
                            handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_IntervalSpeed.ordinal(),1555);
                        }
                        break;
                    case HIDE_NOTIFICTION:
                        if(HudNotifictionManager.getInstance().getHideNumb()>0){
                            HudNotifictionManager.getInstance().setOnlyHide();
                            handler.sendEmptyMessageDelayed(HudEventServiceMsgType.HIDE_NOTIFICTION.ordinal(),1555);
                        }
                        break;

                }
                BleStatuEventSubscriptionSubject.getInstance().sendBleStatu(BleStatu.USER_DO,msgType);
            }catch (Exception e){}
        }
    };


    private HudEvent getHudEvent(){
        return HudEvent.getInstance();
    }








    @Override
    public void init() {
        HudDataShareUtil.getInstance().init(getApplicationContext());
        BleStatuEventSubscriptionSubject.getInstance().attach(bleStatuEventObserver);
        HudTimeManager.getInstance().setListen(timeListen);
        HudImageManeger.getInstance().setListen(imageListen);
        HudIntervalSpeedManager.getInstance().setListen(intervalSpeedListen);
        HudNotifictionManager.getInstance().setListen(notifictionListen);

    }

    @Override
    public void start(Intent intent, int flags, int startId) {

    }

//    @Override
//    public int onStartCommand(Intent intent, int flags, int startId) {
//        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
//            if(HudEventManager.getInstance().getNotificationId()==0||null==HudEventManager.getInstance().getNotification()){
//                return super.onStartCommand(intent, flags, startId);
//
//            }else {
//                startForeground(HudEventManager.getInstance().getNotificationId(), HudEventManager.getInstance().getNotification());//服务前台化只能使用startForeground()方法,不能使用 notificationManager.notify(1,notification); 这个只是启动通知使用的,使用这个方法你只需要等待几秒就会发现报错了
//                return START_STICKY;
//            }
//
//
//        }else {
//            return super.onStartCommand(intent, flags, startId);
//        }
////
//    }




    @Override
    public void close() {
        HudDataShareUtil.getInstance().close();
        handler.removeCallbacksAndMessages(null);
        BleStatuEventSubscriptionSubject.getInstance().detach(bleStatuEventObserver);
    }


}
