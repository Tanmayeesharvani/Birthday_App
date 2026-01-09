package com.example.agecalculater;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Vibrator;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AlarmReceiver extends BroadcastReceiver {


    @Override
    public void onReceive(Context context, Intent intent) {
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        vibrator.vibrate(800);
        LocalDateTime current = null;
        DateTimeFormatter formatter = null, formatter1 = null;
        int c = 0;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            current = LocalDateTime.now();
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            //Toast.makeText(context.getApplicationContext(),current.format(formatter),Toast.LENGTH_LONG).show();
        }


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            formatter1 = DateTimeFormatter.ofPattern("HH");
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            c = Integer.parseInt(current.format(formatter1));
        }

        StringBuffer res = new StringBuffer();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            //    cc = dbc.fetch(current.format(formatter));
        }
        SharedPreferences sp = context.getSharedPreferences("bday", Context.MODE_PRIVATE);

        Map<String, ?> keys = sp.getAll();
        String ss = "";
        for (Map.Entry<String, ?> entry : keys.entrySet()) {
            if (current.getDayOfMonth() < 10) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    ss +=  current.getDayOfMonth() + "/";
                }
            } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    ss += current.getDayOfMonth() + "/";
                }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                if (current.getMonthValue()< 10) {
                    ss += current.getMonthValue()+ "/";
                } else {
                    ss += current.getMonthValue()+"/";
                }
            }
            ss+=current.getYear();
            String tm = (String) entry.getValue();
            String arr[]=tm.split(":");
            tm=arr[1].trim();
            Toast.makeText(context,tm+","+ss,Toast.LENGTH_LONG).show();
            if (tm.equals(ss)) {

                res.append("Birthday of " + entry.getKey());
                res.append("\n");
            }

            //str+=entry.getKey() + ": " + entry.getValue()+"\n";
            // Toast.makeText(getApplicationContext(), entry.getKey() + ": " + entry.getValue().toString(), Toast.LENGTH_LONG).show();
        }

        if (!res.equals("")) {
            Toast.makeText(context, res, Toast.LENGTH_LONG).show();

            addNotification(context, res.toString());
        } else {
            //Toast.makeText(c, "No Meeting on This Day....", Toast.LENGTH_LONG).show();

        }

    }

    private void addNotification(Context context, String res) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Birthday Remainder";
            String description = res;
            int importance = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel channel = new NotificationChannel("1234", name, importance);
            channel.setDescription(description);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            notificationManager.createNotificationChannel(channel);
            Intent intent = new Intent(context, NotificationView.class);
            intent.putExtra("name", res);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_IMMUTABLE);

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "1234")
                    .setSmallIcon(R.drawable.bd)
                    .setContentTitle("BirthDay Notification")
                    .setContentText(res)
                    .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                    .setContentIntent(pendingIntent)
                    .setAutoCancel(true);

            notificationManager.notify(1234, builder.build());
        }
    }
}
