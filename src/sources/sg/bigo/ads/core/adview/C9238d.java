package sg.bigo.ads.core.adview;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.api.AdActivity;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.core.landing.WebViewActivityImpl;

/* renamed from: sg.bigo.ads.core.adview.d */
/* loaded from: classes4.dex */
public final class C9238d {

    /* renamed from: b */
    static volatile boolean f27254b = false;

    /* renamed from: a */
    final a f27255a;

    /* renamed from: sg.bigo.ads.core.adview.d$a */
    public static class a {

        /* renamed from: a */
        final ViewGroup f27256a;

        /* renamed from: b */
        String f27257b;

        /* renamed from: c */
        String f27258c;

        public a(ViewGroup viewGroup) {
            this.f27256a = viewGroup;
        }
    }

    /* renamed from: sg.bigo.ads.core.adview.d$b */
    class b extends Dialog {
        public b(Context context) {
            super(context, C8922R.style.Dialog_FullScreen);
        }

        /* renamed from: a */
        private static void m31062a(View view) {
            View findViewById;
            if (view == null || (findViewById = view.findViewById(C8922R.id.line)) == null) {
                return;
            }
            findViewById.setVisibility(8);
        }

        @Override // android.app.Dialog, android.content.DialogInterface
        public final void dismiss() {
            super.dismiss();
            C9238d.m31061a();
        }

        @Override // android.app.Dialog
        protected final void onCreate(Bundle bundle) {
            boolean z;
            super.onCreate(bundle);
            View m30692a = C9116a.m30692a(getContext(), C8922R.layout.bigo_ad_optionview_feedback, null, false);
            setContentView(m30692a);
            if (TextUtils.isEmpty(C9238d.this.f27255a.f27257b)) {
                z = true;
            } else {
                View findViewById = findViewById(C8922R.id.btn_why_this_ad);
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.d.b.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Context context = view.getContext();
                        String str = C9238d.this.f27255a.f27257b;
                        Intent m29962a = AdActivity.m29962a(context, WebViewActivityImpl.class);
                        m29962a.putExtra("url", str);
                        context.startActivity(m29962a);
                        b.this.dismiss();
                    }
                });
                m31062a(findViewById);
                z = false;
            }
            if (!TextUtils.isEmpty(C9238d.this.f27255a.f27258c)) {
                final View findViewById2 = findViewById(C8922R.id.btn_copy_ru_ad_marker);
                if (findViewById2 != null) {
                    findViewById2.setVisibility(0);
                    findViewById2.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.d.b.2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            if (C9118c.m30717i(findViewById2.getContext(), C9238d.this.f27255a.f27258c)) {
                                Toast.makeText(findViewById2.getContext(), C9116a.m30693a(findViewById2.getContext(), C8922R.string.bigo_ad_feedback_copied, new Object[0]), 0).show();
                            }
                            b.this.dismiss();
                        }
                    });
                }
                if (z) {
                    m31062a(findViewById2);
                }
            }
            m30692a.findViewById(C8922R.id.background).setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.core.adview.d.b.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.dismiss();
                }
            });
        }
    }

    private C9238d(a aVar) {
        this.f27255a = aVar;
    }

    /* synthetic */ C9238d(a aVar, byte b2) {
        this(aVar);
    }

    /* renamed from: a */
    static /* synthetic */ boolean m31061a() {
        f27254b = false;
        return false;
    }
}
