package sg.bigo.ads.core.adview;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import sg.bigo.ads.R;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.core.landing.WebViewActivityImpl;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    static volatile boolean f19390b = false;

    /* renamed from: a, reason: collision with root package name */
    final a f19391a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final ViewGroup f19392a;

        /* renamed from: b, reason: collision with root package name */
        String f19393b;

        /* renamed from: c, reason: collision with root package name */
        String f19394c;

        public a(ViewGroup viewGroup) {
            this.f19392a = viewGroup;
        }
    }

    class b extends Dialog {
        public b(Context context) {
            super(context, R.style.Dialog_FullScreen);
        }

        private static void a(View view) {
            View findViewById;
            if (view == null || (findViewById = view.findViewById(R.id.line)) == null) {
                return;
            }
            findViewById.setVisibility(8);
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public final void dismiss() {
            super.dismiss();
            d.a();
        }

        @Override // android.app.Dialog
        protected final void onCreate(Bundle bundle) {
            boolean z;
            super.onCreate(bundle);
            View a2 = sg.bigo.ads.common.utils.a.a(getContext(), R.layout.bigo_ad_optionview_feedback, null, false);
            setContentView(a2);
            if (TextUtils.isEmpty(d.this.f19391a.f19393b)) {
                z = true;
            } else {
                View findViewById = findViewById(R.id.btn_why_this_ad);
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.d.b.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Context context = view.getContext();
                        String str = d.this.f19391a.f19393b;
                        Intent a3 = AdActivity.a(context, WebViewActivityImpl.class);
                        a3.putExtra("url", str);
                        context.startActivity(a3);
                        b.this.dismiss();
                    }
                });
                a(findViewById);
                z = false;
            }
            if (!TextUtils.isEmpty(d.this.f19391a.f19394c)) {
                final View findViewById2 = findViewById(R.id.btn_copy_ru_ad_marker);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(0);
                    findViewById2.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.d.b.2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (sg.bigo.ads.common.utils.c.i(findViewById2.getContext(), d.this.f19391a.f19394c)) {
                                Toast.makeText(findViewById2.getContext(), sg.bigo.ads.common.utils.a.a(findViewById2.getContext(), R.string.bigo_ad_feedback_copied, new Object[0]), 0).show();
                            }
                            b.this.dismiss();
                        }
                    });
                }
                if (z) {
                    a(findViewById2);
                }
            }
            a2.findViewById(R.id.background).setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.d.b.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.dismiss();
                }
            });
        }
    }

    private d(a aVar) {
        this.f19391a = aVar;
    }

    /* synthetic */ d(a aVar, byte b2) {
        this(aVar);
    }

    static /* synthetic */ boolean a() {
        f19390b = false;
        return false;
    }
}
