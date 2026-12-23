package af.kabulclean;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
public final class MainActivity extends Activity {
    private boolean admin;
    private boolean opened;
    private String url;
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        admin = getPackageName().endsWith(".manager");
        url = "https://YOUR-PILOT-DOMAIN.example" + (admin?"/admin":"/");
        int color = Color.parseColor(admin?"#17435A":"#103E32");
        getWindow().setStatusBarColor(color);
        getWindow().setNavigationBarColor(color);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setLayoutDirection(android.view.View.LAYOUT_DIRECTION_RTL);
        root.setPadding(48,48,48,48);
        root.setBackgroundColor(Color.parseColor("#F1F5F2"));
        ImageView icon = new ImageView(this);
        icon.setImageDrawable(getApplicationInfo().loadIcon(getPackageManager()));
        root.addView(icon,new LinearLayout.LayoutParams(224,224));
        TextView title = new TextView(this);
        title.setText(admin?"کابل پاک | مدیریت":"کابل پاک");
        title.setTextSize(32); title.setTextColor(color); title.setTypeface(Typeface.DEFAULT, Typeface.BOLD); title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView desc = new TextView(this);
        desc.setText(admin?"بررسی خصوصی گزارش‌های شهری":"گزارش مشکلات فضای عمومی");
        desc.setTextSize(18); desc.setGravity(Gravity.CENTER); desc.setTextColor(Color.parseColor("#537164"));
        desc.setPadding(0,24,0,24);root.addView(desc);
        Button open = new Button(this);
        open.setText(admin?"بازکردن پنل مدیریت":"ورود به برنامه");
        GradientDrawable bg=new GradientDrawable();bg.setColor(color);bg.setCornerRadius(32);open.setBackground(bg);open.setTextColor(Color.WHITE);open.setTextSize(18);
        root.addView(open,new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,130));
        open.setOnClickListener(v->launch());
        TextView note=new TextView(this);note.setText("نسخه آزمایشی مستقل. ورود امن در مرورگر دستگاه؛ اتصال اینترنت لازم است.");
        note.setTextSize(14);note.setGravity(Gravity.CENTER);note.setPadding(0,24,0,0);note.setTextColor(Color.parseColor("#537164"));root.addView(note);
        setContentView(root);
        opened=saved!=null&&saved.getBoolean("opened");
        if(!opened){opened=true;root.post(this::launch);}
    }
    @Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);b.putBoolean("opened",opened);}
    private void launch(){
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        i.addCategory(Intent.CATEGORY_BROWSABLE);
        // Standard Android Custom Tabs extras: capable browsers share their normal login session.
        Bundle extras=new Bundle();extras.putBinder("android.support.customtabs.extra.SESSION",null);i.putExtras(extras);
        i.putExtra("android.support.customtabs.extra.TOOLBAR_COLOR",Color.parseColor(admin?"#17435A":"#103E32"));
        try{startActivity(i);}catch(ActivityNotFoundException ignored){Toast.makeText(this,"لطفاً یک مرورگر نصب کنید.",Toast.LENGTH_LONG).show();}
    }
}
