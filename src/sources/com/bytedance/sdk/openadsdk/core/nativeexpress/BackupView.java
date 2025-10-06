package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC3005t;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.p240b.C2856a;
import com.bytedance.sdk.openadsdk.core.p240b.C2857b;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.dislike.C3056b;
import com.bytedance.sdk.openadsdk.p221b.C2729g;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import com.bytedance.sdk.openadsdk.utils.C3165ad;

/* loaded from: classes2.dex */
public abstract class BackupView extends PAGFrameLayout {

    /* renamed from: a */
    private C2729g f11569a;

    /* renamed from: b */
    protected Context f11570b;

    /* renamed from: c */
    protected AbstractC2944q f11571c;

    /* renamed from: d */
    protected C3056b f11572d;

    /* renamed from: e */
    protected TTDislikeDialogAbstract f11573e;

    /* renamed from: f */
    protected String f11574f;

    /* renamed from: g */
    protected int f11575g;

    /* renamed from: h */
    protected int f11576h;

    /* renamed from: i */
    protected int f11577i;

    /* renamed from: j */
    protected boolean f11578j;

    /* renamed from: k */
    protected boolean f11579k;

    /* renamed from: l */
    protected String f11580l;

    /* renamed from: a */
    protected abstract void mo14087a(View view, int i2, C2940m c2940m);

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public BackupView(Context context) {
        super(context);
        this.f11574f = "embeded_ad";
        this.f11578j = true;
        this.f11579k = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public BackupView(Context context, String str) {
        super(context);
        this.f11574f = "embeded_ad";
        this.f11578j = true;
        this.f11579k = true;
        this.f11580l = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public void setDislikeInner(InterfaceC3005t interfaceC3005t) {
        if (interfaceC3005t instanceof C3056b) {
            this.f11572d = (C3056b) interfaceC3005t;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        AbstractC2944q abstractC2944q;
        if (tTDislikeDialogAbstract != null && (abstractC2944q = this.f11571c) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(abstractC2944q.mo16303ac(), this.f11571c.mo16305ae());
        }
        this.f11573e = tTDislikeDialogAbstract;
    }

    /* renamed from: a */
    public void mo15521a() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.f11573e;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        C3056b c3056b = this.f11572d;
        if (c3056b != null) {
            c3056b.mo16980a();
        } else {
            TTDelegateActivity.m13775a(this.f11571c, (String) null);
        }
    }

    protected String getNameOrSource() {
        AbstractC2944q abstractC2944q = this.f11571c;
        if (abstractC2944q == null) {
            return "";
        }
        if (abstractC2944q.mo16301aa() == null || TextUtils.isEmpty(this.f11571c.mo16301aa().m16016b())) {
            return !TextUtils.isEmpty(this.f11571c.mo16237L()) ? this.f11571c.mo16237L() : "";
        }
        return this.f11571c.mo16301aa().m16016b();
    }

    protected String getTitle() {
        if (this.f11571c.mo16301aa() != null && !TextUtils.isEmpty(this.f11571c.mo16301aa().m16016b())) {
            return this.f11571c.mo16301aa().m16016b();
        }
        if (TextUtils.isEmpty(this.f11571c.mo16237L())) {
            return !TextUtils.isEmpty(this.f11571c.mo16247V()) ? this.f11571c.mo16247V() : "";
        }
        return this.f11571c.mo16237L();
    }

    protected String getDescription() {
        if (TextUtils.isEmpty(this.f11571c.mo16247V())) {
            return !TextUtils.isEmpty(this.f11571c.mo16248W()) ? this.f11571c.mo16248W() : "";
        }
        return this.f11571c.mo16247V();
    }

    public float getRealWidth() {
        return C3165ad.m18383c(this.f11570b, this.f11575g);
    }

    public float getRealHeight() {
        return C3165ad.m18383c(this.f11570b, this.f11576h);
    }

    /* renamed from: a */
    protected void m16540a(View view, boolean z) {
        C2857b c2857b;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.f11570b;
            AbstractC2944q abstractC2944q = this.f11571c;
            String str = this.f11574f;
            c2857b = new C2856a(context, abstractC2944q, str, C3164ac.m18271a(str));
        } else {
            Context context2 = this.f11570b;
            AbstractC2944q abstractC2944q2 = this.f11571c;
            String str2 = this.f11574f;
            c2857b = new C2857b(context2, abstractC2944q2, str2, C3164ac.m18271a(str2));
        }
        view.setOnTouchListener(c2857b);
        view.setOnClickListener(c2857b);
        c2857b.m15484a(new InterfaceC2967a() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.InterfaceC2967a
            /* renamed from: a */
            public void mo16541a(View view2, int i2, C2940m c2940m) {
                BackupView.this.mo14087a(view2, i2, c2940m);
            }
        });
    }

    protected NativeVideoTsView getVideoView() {
        NativeVideoTsView nativeVideoTsView;
        AbstractC2944q abstractC2944q = this.f11571c;
        if (abstractC2944q != null && this.f11570b != null) {
            if (AbstractC2944q.m16212c(abstractC2944q)) {
                try {
                    nativeVideoTsView = new NativeVideoTsView(this.f11570b, this.f11571c, this.f11574f, true, false, this.f11569a);
                    nativeVideoTsView.setVideoCacheUrl(this.f11580l);
                    nativeVideoTsView.setControllerStatusCallBack(new NativeVideoTsView.InterfaceC3026b() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.2
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.InterfaceC3026b
                        /* renamed from: a */
                        public void mo14079a(boolean z, long j2, long j3, long j4, boolean z2) {
                        }
                    });
                    nativeVideoTsView.setIsAutoPlay(this.f11578j);
                    nativeVideoTsView.setIsQuiet(this.f11579k);
                } catch (Throwable unused) {
                }
                if (!AbstractC2944q.m16212c(this.f11571c) && nativeVideoTsView != null && nativeVideoTsView.m17219a(0L, true, false)) {
                    return nativeVideoTsView;
                }
            }
            nativeVideoTsView = null;
            if (!AbstractC2944q.m16212c(this.f11571c)) {
            }
        }
        return null;
    }

    /* renamed from: a */
    protected void m16538a(int i2) {
        this.f11579k = C2985o.m16727d().mo16881c(String.valueOf(this.f11577i));
        int mo16875b = C2985o.m16727d().mo16875b(i2);
        if (3 == mo16875b) {
            this.f11578j = false;
            return;
        }
        int m13509c = C2531o.m13509c(C2985o.m16723a());
        if (1 == mo16875b && C3164ac.m18302d(m13509c)) {
            this.f11578j = true;
            return;
        }
        if (2 == mo16875b) {
            if (C3164ac.m18306e(m13509c) || C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c)) {
                this.f11578j = true;
                return;
            }
            return;
        }
        if (5 == mo16875b) {
            if (C3164ac.m18302d(m13509c) || C3164ac.m18309f(m13509c)) {
                this.f11578j = true;
            }
        }
    }

    /* renamed from: a */
    protected void m16539a(View view) {
        AbstractC2944q abstractC2944q = this.f11571c;
        if (abstractC2944q == null || abstractC2944q.mo16236K() == null || view == null) {
            return;
        }
        m16540a(view, this.f11571c.mo16422w() == 1 && this.f11578j);
    }
}
