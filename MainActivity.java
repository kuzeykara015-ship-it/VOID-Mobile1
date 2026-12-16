package com.voidstudio.mobile;

import android.app.*;
import android.os.*;
import android.content.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.provider.Settings;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.content.res.ColorStateList;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    int bg=Color.rgb(9,10,18), panel=Color.rgb(20,23,39), purple=Color.rgb(167,139,250);
    EditText editor; TextView console;
    LinearLayout root;
    int dp(float v){return (int)(v*getResources().getDisplayMetrics().density);}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);return t;}
    GradientDrawable shape(int color,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(15));if(stroke!=0)d.setStroke(dp(1),stroke);return d;}
    Button button(String label, boolean primary, Runnable action){
        Button b=new Button(this); b.setText(label); b.setTextColor(Color.WHITE); b.setAllCaps(false);
        b.setTextSize(13); b.setBackground(shape(primary?Color.rgb(112,71,197):Color.rgb(32,36,56),Color.rgb(48,52,74)));
        b.setOnClickListener(v->action.run()); return b;
    }
    LinearLayout column(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);return l;}
    LinearLayout row(){LinearLayout l=new LinearLayout(this);l.setOrientation(0);l.setGravity(Gravity.CENTER_VERTICAL);return l;}
    void pad(View v,int a){v.setPadding(dp(a),dp(a),dp(a),dp(a));}
    @Override public void onCreate(Bundle b){super.onCreate(b); build();}
    void build(){
        ScrollView scroll=new ScrollView(this); root=column();root.setBackgroundColor(bg);pad(root,16);scroll.addView(root);setContentView(scroll);
        LinearLayout head=row(); TextView logo=text("◈  VOID",24,Color.WHITE);logo.setTypeface(null,Typeface.BOLD);head.addView(logo,new LinearLayout.LayoutParams(0,-2,1));head.addView(text("MOBILE  •  v1.0",10,purple));root.addView(head);
        TextView title=text("Kontrol sende.",28,Color.WHITE);title.setTypeface(null,Typeface.BOLD);LinearLayout.LayoutParams tp=new LinearLayout.LayoutParams(-1,-2);tp.topMargin=dp(22);root.addView(title,tp);
        TextView sub=text("Keysiz • Android telefon + tablet",13,0xff9299b2);root.addView(sub);
        LinearLayout card=column();card.setBackground(shape(panel,0xff2c3047));pad(card,13);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.topMargin=dp(18);root.addView(card,cp);
        LinearLayout erow=row();erow.addView(text("main.lua",14,0xffd9d1ff),new LinearLayout.LayoutParams(0,-2,1));erow.addView(text("LUAU EDITOR",10,purple));card.addView(erow);
        editor=new EditText(this);editor.setGravity(Gravity.TOP|Gravity.LEFT);editor.setTextColor(0xffded7ff);editor.setTextSize(13);editor.setTypeface(Typeface.MONOSPACE);editor.setPadding(dp(10),dp(14),dp(10),dp(14));editor.setMinLines(12);editor.setBackgroundColor(0xff0d101a);editor.setText("-- VOID Script Studio\\n-- Bağımsız Luau editörü\\n\\nlocal message = \\"Hello, VOID!\\"\\nprint(message)");LinearLayout.LayoutParams ep=new LinearLayout.LayoutParams(-1,-2);ep.topMargin=dp(12);card.addView(editor,ep);
        LinearLayout actions=row();actions.setPadding(0,dp(10),0,0);actions.addView(button("Test çıktısı",true,this::testCode),new LinearLayout.LayoutParams(0,dp(48),1));actions.addView(button("Kaydet",false,this::saveCode),new LinearLayout.LayoutParams(0,dp(48),1));card.addView(actions);
        console=text("VOID hazır. Kodunu test etmek için düğmeye bas.",12,0xffaeb6ca);console.setTypeface(Typeface.MONOSPACE);console.setPadding(dp(4),dp(15),dp(4),dp(8));root.addView(console);
        LinearLayout panelCard=column();panelCard.setBackground(shape(panel,0xff2c3047));pad(panelCard,13);LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,-2);pp.topMargin=dp(14);root.addView(panelCard,pp);
        TextView ptitle=text("◈  HIZLI ERİŞİM",14,Color.WHITE);panelCard.addView(ptitle);
        panelCard.addView(button("Roblox'u aç",true,this::launchRoblox),new LinearLayout.LayoutParams(-1,dp(48)));
        panelCard.addView(button("Yüzen VOID simgesini etkinleştir",false,this::enableOverlay),new LinearLayout.LayoutParams(-1,dp(48)));
        TextView note=text("Bu uygulama bağımsız editör ve ekran panelidir. Roblox'a kod enjekte etmez, oyun belleğine müdahale etmez.",11,0xff9299b2);note.setPadding(0,dp(14),0,dp(20));root.addView(note);
    }
    void testCode(){
        String s=editor.getText().toString();java.util.regex.Matcher m=java.util.regex.Pattern.compile("print\\\\s*\\\\(\\\\s*[\\"']([^\\"']*)[\\"']\\\\s*\\\\)").matcher(s);
        StringBuilder out=new StringBuilder();while(m.find())out.append("✓ ").append(m.group(1)).append("\\n");
        console.setText(out.length()>0?out.toString():"Test modu: print(\\"metin\\") satırları aranıyor. Bu gerçek Luau çalışma motoru değildir.");
    }
    void saveCode(){getPreferences(0).edit().putString("script",editor.getText().toString()).apply();Toast.makeText(this,"Script cihaza kaydedildi",Toast.LENGTH_SHORT).show();}
    void launchRoblox(){Intent i=getPackageManager().getLaunchIntentForPackage("com.roblox.client");if(i==null){Toast.makeText(this,"Roblox yüklü görünmüyor. Önce Roblox'u yükle.",Toast.LENGTH_LONG).show();return;}startActivity(i);}
    void enableOverlay(){
        if(!Settings.canDrawOverlays(this)){Intent i=new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:"+getPackageName()));startActivity(i);return;}
        startService(new Intent(this,OverlayService.class));Toast.makeText(this,"VOID yüzen simgesi etkin",Toast.LENGTH_SHORT).show();
    }
    @Override protected void onResume(){super.onResume();if(editor!=null){String s=getPreferences(0).getString("script",null);if(s!=null)editor.setText(s);}}
}
