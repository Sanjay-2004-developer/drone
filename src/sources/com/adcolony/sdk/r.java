package com.adcolony.sdk;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.adcolony.sdk.e0;

/* loaded from: classes.dex */
class r {

    /* renamed from: a, reason: collision with root package name */
    private h0 f596a;

    /* renamed from: b, reason: collision with root package name */
    private AlertDialog f597b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f598c;

    class a implements j0 {
        a() {
        }

        @Override // com.adcolony.sdk.j0
        public void a(h0 h0Var) {
            if (!com.adcolony.sdk.a.c() || !(com.adcolony.sdk.a.a() instanceof Activity)) {
                new e0.a().a("Missing Activity reference, can't build AlertDialog.").a(e0.f366i);
            } else if (c0.b(h0Var.a(), "on_resume")) {
                r.this.f596a = h0Var;
            } else {
                r.this.a(h0Var);
            }
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f600a;

        b(h0 h0Var) {
            this.f600a = h0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            r.this.f597b = null;
            dialogInterface.dismiss();
            f1 b2 = c0.b();
            c0.b(b2, "positive", true);
            r.this.f598c = false;
            this.f600a.a(b2).c();
        }
    }

    class c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f602a;

        c(h0 h0Var) {
            this.f602a = h0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            r.this.f597b = null;
            dialogInterface.dismiss();
            f1 b2 = c0.b();
            c0.b(b2, "positive", false);
            r.this.f598c = false;
            this.f602a.a(b2).c();
        }
    }

    class d implements DialogInterface.OnCancelListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h0 f604a;

        d(h0 h0Var) {
            this.f604a = h0Var;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            r.this.f597b = null;
            r.this.f598c = false;
            f1 b2 = c0.b();
            c0.b(b2, "positive", false);
            this.f604a.a(b2).c();
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AlertDialog.Builder f606a;

        e(AlertDialog.Builder builder) {
            this.f606a = builder;
        }

        @Override // java.lang.Runnable
        public void run() {
            r.this.f598c = true;
            r.this.f597b = this.f606a.show();
        }
    }

    r() {
        com.adcolony.sdk.a.a("Alert.show", new a());
    }

    void c() {
        h0 h0Var = this.f596a;
        if (h0Var != null) {
            a(h0Var);
            this.f596a = null;
        }
    }

    boolean b() {
        return this.f598c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(h0 h0Var) {
        Context a2 = com.adcolony.sdk.a.a();
        if (a2 == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(a2, R.style.Theme.Material.Dialog.Alert);
        f1 a3 = h0Var.a();
        String h2 = c0.h(a3, "message");
        String h3 = c0.h(a3, "title");
        String h4 = c0.h(a3, "positive");
        String h5 = c0.h(a3, "negative");
        builder.setMessage(h2);
        builder.setTitle(h3);
        builder.setPositiveButton(h4, new b(h0Var));
        if (!h5.equals("")) {
            builder.setNegativeButton(h5, new c(h0Var));
        }
        builder.setOnCancelListener(new d(h0Var));
        z0.b(new e(builder));
    }

    AlertDialog a() {
        return this.f597b;
    }

    void a(AlertDialog alertDialog) {
        this.f597b = alertDialog;
    }
}
