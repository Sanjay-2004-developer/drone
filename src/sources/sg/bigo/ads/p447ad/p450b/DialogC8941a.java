package sg.bigo.ads.p447ad.p450b;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.common.utils.C9116a;

/* renamed from: sg.bigo.ads.ad.b.a */
/* loaded from: classes4.dex */
final class DialogC8941a extends Dialog {

    /* renamed from: a */
    private a f25327a;

    /* renamed from: sg.bigo.ads.ad.b.a$a */
    interface a {
        /* renamed from: a */
        void mo29571a();

        /* renamed from: b */
        void mo29572b();

        /* renamed from: c */
        void mo29573c();
    }

    public DialogC8941a(Context context) {
        super(context, C8922R.style.BigoAd_Dialog_Fullscreen);
        setCanceledOnTouchOutside(true);
    }

    /* renamed from: a */
    public final void m29570a(a aVar) {
        this.f25327a = aVar;
        getWindow().setFlags(8, 8);
        super.show();
        getWindow().getDecorView().setSystemUiVisibility(5894);
        getWindow().clearFlags(8);
    }

    @Override // android.app.Dialog
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View m30692a = C9116a.m30692a(getContext(), C8922R.layout.bigo_ad_dialog_reward_retain, null, false);
        setContentView(m30692a);
        m30692a.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.b.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC8941a.this.dismiss();
            }
        });
        m30692a.findViewById(C8922R.id.btn_resume).setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.b.a.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (DialogC8941a.this.f25327a != null) {
                    a unused = DialogC8941a.this.f25327a;
                }
                DialogC8941a.this.dismiss();
            }
        });
        m30692a.findViewById(C8922R.id.btn_skip).setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.b.a.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (DialogC8941a.this.f25327a != null) {
                    DialogC8941a.this.f25327a.mo29573c();
                }
                DialogC8941a.this.dismiss();
            }
        });
    }

    @Override // android.app.Dialog
    protected final void onStart() {
        super.onStart();
        a aVar = this.f25327a;
        if (aVar != null) {
            aVar.mo29571a();
        }
    }

    @Override // android.app.Dialog
    protected final void onStop() {
        super.onStop();
        a aVar = this.f25327a;
        if (aVar != null) {
            aVar.mo29572b();
            this.f25327a = null;
        }
    }
}
