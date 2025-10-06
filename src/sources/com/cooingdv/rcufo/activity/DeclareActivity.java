package com.cooingdv.rcufo.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cooingdv.rcufo.C3197R;
import com.cooingdv.rcufo.tools.IConstants;
import com.cooingdv.rcufo.tools.PreferencesHelper;
import com.cooingdv.rcufo.utils.AppUtils;
import com.cooingdv.rcufo.utils.LocalUtil;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.util.Locale;

/* loaded from: classes2.dex */
public class DeclareActivity extends Activity implements View.OnClickListener {
    private int flag;
    private LinearLayout layoutDeclare;
    private TextView mTextView;
    private WebView mWebView;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C3197R.layout.activity_declare);
        this.layoutDeclare = (LinearLayout) findViewById(C3197R.id.layout_declare);
        this.mWebView = (WebView) findViewById(C3197R.id.declare_privacy_policy_webview);
        this.mTextView = (TextView) findViewById(C3197R.id.declare_tv);
        ((ImageView) findViewById(C3197R.id.declare_back_btn)).setOnClickListener(this);
        initWebView();
        initTextView();
    }

    private void initTextView() {
        int i2;
        int i3;
        int i4;
        int i5 = PreferencesHelper.getSharedPreferences(getApplicationContext()).getInt(IConstants.KEY_LANGUAGE_FLAG, LocalUtil.getLocaleLanguage(this));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "\u3000\u3000").append((CharSequence) getString(C3197R.string.string_declare1));
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.cooingdv.rcufo.activity.DeclareActivity.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (DeclareActivity.this.layoutDeclare.getVisibility() == 0) {
                    DeclareActivity.this.layoutDeclare.setVisibility(8);
                }
                if (DeclareActivity.this.flag == 0) {
                    DeclareActivity.this.mWebView.loadUrl("file:///android_asset/user_agreement_chinese.html");
                } else {
                    DeclareActivity.this.mWebView.loadUrl("file:///android_asset/user_agreement_english.html");
                }
                DeclareActivity.this.mWebView.setVisibility(0);
            }
        };
        ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: com.cooingdv.rcufo.activity.DeclareActivity.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                if (DeclareActivity.this.layoutDeclare.getVisibility() == 0) {
                    DeclareActivity.this.layoutDeclare.setVisibility(8);
                }
                if (DeclareActivity.this.flag == 0) {
                    DeclareActivity.this.mWebView.loadUrl("file:///android_asset/privacy_policy_chinese.html");
                } else {
                    DeclareActivity.this.mWebView.loadUrl("file:///android_asset/privacy_policy_english.html");
                }
                DeclareActivity.this.mWebView.setVisibility(0);
            }
        };
        int i6 = 19;
        if (i5 == 0) {
            i3 = 23;
            i6 = 12;
            i4 = 19;
            i2 = 16;
        } else if (i5 == 2) {
            i6 = 27;
            i4 = 54;
            i3 = 82;
            i2 = 50;
        } else {
            i2 = 47;
            if (i5 == 3) {
                i3 = 76;
                i6 = 28;
                i4 = 52;
            } else if (i5 == 4) {
                i3 = 36;
                i4 = 28;
                i2 = 25;
            } else if (i5 == 5) {
                i6 = 28;
                i4 = 50;
                i3 = 73;
            } else {
                i3 = 63;
                i4 = 49;
                i2 = 44;
                if (i5 != 6 && i5 == 7) {
                    i3 = 85;
                    i6 = 33;
                    i4 = 60;
                    i2 = 53;
                } else {
                    i6 = 30;
                }
            }
        }
        spannableStringBuilder.setSpan(clickableSpan, i6, i2, 33);
        spannableStringBuilder.setSpan(clickableSpan2, i4, i3, 33);
        this.mTextView.setText(spannableStringBuilder);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#303F9F"));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(Color.parseColor("#303F9F"));
        spannableStringBuilder.setSpan(foregroundColorSpan, i6, i2, 33);
        spannableStringBuilder.setSpan(foregroundColorSpan2, i4, i3, 33);
        this.mTextView.setMovementMethod(LinkMovementMethod.getInstance());
        this.mTextView.setText(spannableStringBuilder);
    }

    private void initWebView() {
        this.mWebView.setWebViewClient(new WebViewClient());
        this.mWebView.setScrollBarStyle(0);
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName(C7963C.UTF8_NAME);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        setLanguage();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != C3197R.id.declare_back_btn) {
            return;
        }
        if (this.layoutDeclare.getVisibility() != 0) {
            this.layoutDeclare.setVisibility(0);
            this.mWebView.setVisibility(8);
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.layoutDeclare.getVisibility() != 0) {
            this.layoutDeclare.setVisibility(0);
            this.mWebView.setVisibility(8);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AppUtils.attachBaseContext(context));
    }

    public void setLanguage() {
        int i2 = PreferencesHelper.getSharedPreferences(this).getInt(IConstants.KEY_LANGUAGE_FLAG, LocalUtil.getLocaleLanguage(this));
        this.flag = i2;
        Locale language = AppUtils.getLanguage(i2);
        if (language != null) {
            AppUtils.setLanguage(getApplicationContext(), language);
        }
    }
}
