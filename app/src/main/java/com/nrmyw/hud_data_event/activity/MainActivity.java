package com.nrmyw.hud_data_event.activity;

import android.media.MediaParser;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.newbee.ble_lib.NewBeeBleManager;
import com.nrmyw.ble_event_lib.type.BleSendBitmapQualityType;
import com.nrmyw.hud_data_event.R;
import com.nrmyw.hud_data_event_lib.HudEventManager;
import com.nrmyw.hud_data_event_lib.share.HudDataShareUtil;
import com.nrmyw.hud_data_event_lib.util.VersionUtil;


public class MainActivity extends AppCompatActivity {

    private TextView tv;
    private Button sendTimeBT,sendSpeedBT;
    private View.OnClickListener onClickListener=new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            if(null==v){
                return;
            }
            switch (v.getId()){
                case R.id.bt_send_time:
//                    HudEvent.getInstance().sendTime();
                    break;
                case R.id.bt_send_speed:
//                    HudEvent.getInstance().sendNowSpeed(165);
                    break;
            }
        }
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tv=findViewById(R.id.tv);
        sendTimeBT=findViewById(R.id.bt_send_time);
        sendSpeedBT=findViewById(R.id.bt_send_speed);
        sendTimeBT.setOnClickListener(onClickListener);
        sendSpeedBT.setOnClickListener(onClickListener);
        Log.i("kankanshibushikong","kankanshibushikong"+(null==HudEventManager.getInstance().getHudEvent()));
        NewBeeBleManager.getInstance().nowGetAllPermissions();
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("1.2.9","1.2.8"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("1.2.9","1.2.8fs"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("1.2.9","1.2.90"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("1.2","1.2.8"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("3.2.9","1.2.8"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("329","128"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("128","329"));
        Log.i("kankanshibushikong","kankanshibushikong"+ VersionUtil.compare("1.2.9","1.2.09"));
        HudDataShareUtil.getInstance().init(getApplicationContext());
        HudDataShareUtil.getInstance().setNowMac("123456");
        HudDataShareUtil.getInstance().setOtaVersion("1.2.09");
        HudDataShareUtil.getInstance().updateOk();
        Log.i("kankanshibushikong","kankanshibushikong:version---"+ HudDataShareUtil.getInstance().getShareVersion());

        String test="A241021001";
        HudDataShareUtil.getInstance().init(this);
        HudDataShareUtil.getInstance().shareSnCode(test);
        HudEventManager.getInstance().getHudEvent().queSN();;





    }


}
