package com.example.dialer;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_PERMISSIONS = 1;
    private ListView lvCallRecords;
    private CallRecordAdapter adapter;
    private List<CallRecord> callRecords;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvCallRecords = findViewById(R.id.lv_call_records);

        // 检查并请求权限
        checkPermissions();

        // 初始化模拟数据
        initMockData();

        // 设置适配器
        adapter = new CallRecordAdapter(this, callRecords);
        lvCallRecords.setAdapter(adapter);
    }

    private void checkPermissions() {
        String[] permissions = {
                Manifest.permission.CALL_PHONE,
                Manifest.permission.READ_PHONE_STATE,
                Manifest.permission.READ_CALL_LOG,
                Manifest.permission.WRITE_CALL_LOG,
                Manifest.permission.SYSTEM_ALERT_WINDOW
        };

        List<String> needPermissions = new ArrayList<>();
        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                needPermissions.add(permission);
            }
        }

        if (!needPermissions.isEmpty()) {
            ActivityCompat.requestPermissions(this, needPermissions.toArray(new String[0]), REQUEST_PERMISSIONS);
        }
    }

    private void initMockData() {
        callRecords = new ArrayList<>();
        callRecords.add(new CallRecord("13800138000", true, new Date(System.currentTimeMillis() - 3600000), 125));
        callRecords.add(new CallRecord("13900139000", false, new Date(System.currentTimeMillis() - 7200000), 0));
        callRecords.add(new CallRecord("18888888888", true, new Date(System.currentTimeMillis() - 10800000), 342));
        callRecords.add(new CallRecord("15555555555", true, new Date(System.currentTimeMillis() - 14400000), 89));
        callRecords.add(new CallRecord("13500135000", false, new Date(System.currentTimeMillis() - 18000000), 0));
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_PERMISSIONS) {
            // 权限请求结果处理
        }
    }
}
