package com.example.dialer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.List;

public class CallRecordAdapter extends ArrayAdapter<CallRecord> {
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public CallRecordAdapter(Context context, List<CallRecord> records) {
        super(context, 0, records);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        CallRecord record = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_call_record, parent, false);
        }

        TextView tvPhoneNumber = convertView.findViewById(R.id.tv_phone_number);
        TextView tvStatus = convertView.findViewById(R.id.tv_status);
        TextView tvDate = convertView.findViewById(R.id.tv_date);
        TextView tvDuration = convertView.findViewById(R.id.tv_duration);

        tvPhoneNumber.setText(record.getPhoneNumber());
        tvStatus.setText(record.isSuccess() ? "通话成功" : "通话失败");
        tvStatus.setTextColor(record.isSuccess() ? getContext().getResources().getColor(R.color.colorSuccess) : getContext().getResources().getColor(R.color.colorFailed));
        tvDate.setText(DATE_FORMAT.format(record.getCallDate()));
        tvDuration.setText(formatDuration(record.getDuration()));

        return convertView;
    }

    private String formatDuration(long duration) {
        if (duration < 60) {
            return duration + "秒";
        } else {
            long minutes = duration / 60;
            long seconds = duration % 60;
            return minutes + "分" + seconds + "秒";
        }
    }
}
