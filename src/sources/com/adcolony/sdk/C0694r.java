package com.adcolony.sdk;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.adcolony.sdk.C0666e0;

/* renamed from: com.adcolony.sdk.r */
/* loaded from: classes.dex */
class C0694r {

    /* renamed from: a */
    private C0675h0 f739a;

    /* renamed from: b */
    private AlertDialog f740b;

    /* renamed from: c */
    private boolean f741c;

    /* renamed from: com.adcolony.sdk.r$a */
    class a implements InterfaceC0679j0 {
        a() {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (!C0653a.m161c() || !(C0653a.m152a() instanceof Activity)) {
                new C0666e0.a().m427a("Missing Activity reference, can't build AlertDialog.").m428a(C0666e0.f464i);
            } else if (C0660c0.m326b(c0675h0.m537a(), "on_resume")) {
                C0694r.this.f739a = c0675h0;
            } else {
                C0694r.this.m863a(c0675h0);
            }
        }
    }

    /* renamed from: com.adcolony.sdk.r$b */
    class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C0675h0 f743a;

        b(C0675h0 c0675h0) {
            this.f743a = c0675h0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            C0694r.this.f740b = null;
            dialogInterface.dismiss();
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m329b(m323b, "positive", true);
            C0694r.this.f741c = false;
            this.f743a.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.r$c */
    class c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ C0675h0 f745a;

        c(C0675h0 c0675h0) {
            this.f745a = c0675h0;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            C0694r.this.f740b = null;
            dialogInterface.dismiss();
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m329b(m323b, "positive", false);
            C0694r.this.f741c = false;
            this.f745a.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.r$d */
    class d implements DialogInterface.OnCancelListener {

        /* renamed from: a */
        final /* synthetic */ C0675h0 f747a;

        d(C0675h0 c0675h0) {
            this.f747a = c0675h0;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C0694r.this.f740b = null;
            C0694r.this.f741c = false;
            C0670f1 m323b = C0660c0.m323b();
            C0660c0.m329b(m323b, "positive", false);
            this.f747a.m538a(m323b).m541c();
        }
    }

    /* renamed from: com.adcolony.sdk.r$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AlertDialog.Builder f749a;

        e(AlertDialog.Builder builder) {
            this.f749a = builder;
        }

        @Override // java.lang.Runnable
        public void run() {
            C0694r.this.f741c = true;
            C0694r.this.f740b = this.f749a.show();
        }
    }

    C0694r() {
        C0653a.m158a("Alert.show", new a());
    }

    /* renamed from: c */
    void m869c() {
        C0675h0 c0675h0 = this.f739a;
        if (c0675h0 != null) {
            m863a(c0675h0);
            this.f739a = null;
        }
    }

    /* renamed from: b */
    boolean m868b() {
        return this.f741c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m863a(C0675h0 c0675h0) {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(m152a, R.style.Theme.Material.Dialog.Alert);
        C0670f1 m537a = c0675h0.m537a();
        String m337h = C0660c0.m337h(m537a, "message");
        String m337h2 = C0660c0.m337h(m537a, "title");
        String m337h3 = C0660c0.m337h(m537a, "positive");
        String m337h4 = C0660c0.m337h(m537a, "negative");
        builder.setMessage(m337h);
        builder.setTitle(m337h2);
        builder.setPositiveButton(m337h3, new b(c0675h0));
        if (!m337h4.equals("")) {
            builder.setNegativeButton(m337h4, new c(c0675h0));
        }
        builder.setOnCancelListener(new d(c0675h0));
        C0711z0.m1071b(new e(builder));
    }

    /* renamed from: a */
    AlertDialog m866a() {
        return this.f740b;
    }

    /* renamed from: a */
    void m867a(AlertDialog alertDialog) {
        this.f740b = alertDialog;
    }
}
