package com.example.dialer;

import android.app.Application;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;

import com.yhao.floatwindow.FloatWindow;
import com.yhao.floatwindow.MoveType;
import com.yhao.floatwindow.Screen;

public class DialerApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        // 创建拨号悬浮按钮
        ImageView dialButton = new ImageView(getApplicationContext());
        dialButton.setImageResource(R.drawable.ic_dialer);
        dialButton.setScaleType(ImageView.ScaleType.CENTER_INSIDE);

        FloatWindow
                .with(getApplicationContext())
                .setView(dialButton)
                .setWidth(Screen.width, 0.15f)
                .setHeight(Screen.width, 0.15f)
                .setX(Screen.width, 0.85f)
                .setY(Screen.height, 0.5f)
                .setMoveType(MoveType.slide)
                .setDesktopShow(true)
                .build();

        // 设置悬浮按钮点击事件
        dialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), DialerActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
            }
        });
    }
}
