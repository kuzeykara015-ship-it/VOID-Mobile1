package com.voidstudio.mobile;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.os.*;
import android.view.*;
import android.widget.*;

public class OverlayService extends Service {
    WindowManager wm; View bubble; WindowManager.LayoutParams params;
    int dp(float x){return (int)(x*getResources().getDisplayMetrics().density);}
    @Override public IBinder onBind(Intent i){return null;}
    @Override public void onCreate(){super.onCreate();wm=(WindowManager)getSystemService(WINDOW_SERVICE);
        TextView b=new TextView(this);b.setText("◈");b.setTextSize(25);b.setTextColor(0xff160d27);b.setGravity(Gravity.CENTER);
        GradientDrawable gd=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffc2a8ff,0xff8054d5});gd.setCornerRadius(dp(22));gd.setStroke(dp(2),0xffe0d2ff);b.setBackground(gd);
        params=new WindowManager.LayoutParams(dp(58),dp(58),Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);
        params.gravity=Gravity.TOP|Gravity.END;params.x=dp(12);params.y=dp(180);
        b.setOnTouchListener(new View.OnTouchListener(){float sx,sy;int ox,oy;long down;
            public boolean onTouch(View v,android.view.MotionEvent e){if(e.getAction()==0){sx=e.getRawX();sy=e.getRawY();ox=params.x;oy=params.y;down=System.currentTimeMillis();return true;}
            if(e.getAction()==2){params.x=ox-(int)(e.getRawX()-sx);params.y=oy+(int)(e.getRawY()-sy);wm.updateViewLayout(b,params);return true;}
            if(e.getAction()==1){if(Math.abs(e.getRawX()-sx)<dp(8)&&Math.abs(e.getRawY()-sy)<dp(8))showPanel();return true;}return false;}});
        bubble=b;wm.addView(bubble,params);
    }
    void showPanel(){final WindowManager.LayoutParams p=new WindowManager.LayoutParams(dp(270),-2,Build.VERSION.SDK_INT>=26?WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY:WindowManager.LayoutParams.TYPE_PHONE,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT);p.gravity=Gravity.CENTER;
        LinearLayout box=new LinearLayout(this);box.setOrientation(1);box.setPadding(dp(16),dp(14),dp(16),dp(14));GradientDrawable bg=new GradientDrawable();bg.setColor(0xff121523);bg.setCornerRadius(dp(18));bg.setStroke(dp(1),0xff7256a8);box.setBackground(bg);
        TextView title=new TextView(this);title.setText("◈  VOID PANEL");title.setTextColor(-1);title.setTextSize(18);title.setPadding(0,0,0,dp(10));box.addView(title);
        TextView desc=new TextView(this);desc.setText("Script Studio açık. Roblox üzerinde kod çalıştırma veya enjeksiyon özelliği bulunmaz.");desc.setTextColor(0xffc0bfd0);desc.setTextSize(13);desc.setPadding(0,0,0,dp(12));box.addView(desc);
        Button close=new Button(this);close.setText("Kapat");close.setOnClickListener(v->wm.removeView(box));box.addView(close);
        wm.addView(box,p);
    }
    @Override public void onDestroy(){super.onDestroy();if(bubble!=null)wm.removeView(bubble);}
}
