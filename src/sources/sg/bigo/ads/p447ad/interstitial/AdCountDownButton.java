package sg.bigo.ads.p447ad.interstitial;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import sg.bigo.ads.C8922R;
import sg.bigo.ads.common.utils.AbstractC9129n;
import sg.bigo.ads.common.utils.C9116a;
import sg.bigo.ads.common.utils.C9120e;
import sg.bigo.ads.common.utils.C9132q;

/* loaded from: classes4.dex */
public class AdCountDownButton extends FrameLayout {

    /* renamed from: a */
    protected final Context f25427a;

    /* renamed from: b */
    AbstractC9129n f25428b;

    /* renamed from: c */
    public boolean f25429c;

    /* renamed from: d */
    private boolean f25430d;

    /* renamed from: e */
    private boolean f25431e;

    /* renamed from: f */
    private boolean f25432f;

    /* renamed from: g */
    private View f25433g;

    /* renamed from: h */
    private View f25434h;

    /* renamed from: i */
    private TextView f25435i;

    /* renamed from: sg.bigo.ads.ad.interstitial.AdCountDownButton$a */
    public interface InterfaceC8953a {
        /* renamed from: a */
        void mo29708a();
    }

    /* renamed from: sg.bigo.ads.ad.interstitial.AdCountDownButton$b */
    public interface InterfaceC8954b {
        /* renamed from: a */
        void mo29709a();
    }

    public AdCountDownButton(Context context) {
        this(context, null);
    }

    public AdCountDownButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdCountDownButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f25429c = true;
        this.f25430d = false;
        this.f25432f = false;
        this.f25427a = context;
        setClickable(true);
        TypedArray typedArray = null;
        try {
            typedArray = getContext().obtainStyledAttributes(attributeSet, C8922R.styleable.AdCountDownButton);
            C9116a.m30692a(context, typedArray.getResourceId(C8922R.styleable.AdCountDownButton_customLayout, 0), this, true);
            this.f25433g = findViewById(C8922R.id.btn_close);
            this.f25434h = findViewById(C8922R.id.view_stroke);
            this.f25435i = (TextView) findViewById(C8922R.id.text_countdown);
        } finally {
            if (typedArray != null) {
                typedArray.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29694a(boolean z) {
        m29698e();
        this.f25435i.setVisibility(z ? 0 : 8);
        this.f25434h.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m29696b(long j2) {
        this.f25435i.setText(C9132q.m30787a("%d".concat(this.f25432f ? ApsMetricsDataMap.APSMETRICS_FIELD_SDK : ""), Integer.valueOf(Math.round(j2 / 1000.0f))));
    }

    /* renamed from: b */
    static /* synthetic */ boolean m29697b(AdCountDownButton adCountDownButton) {
        adCountDownButton.f25429c = true;
        return true;
    }

    /* renamed from: e */
    private void m29698e() {
        this.f25433g.setVisibility(0);
        this.f25433g.setClickable(true);
        this.f25433g.animate().alpha(1.0f).setDuration(200L).start();
    }

    /* renamed from: f */
    private void m29699f() {
        this.f25433g.setVisibility(0);
        this.f25433g.setAlpha(0.2f);
        this.f25433g.setClickable(false);
    }

    /* renamed from: a */
    public final void m29700a() {
        AbstractC9129n abstractC9129n = this.f25428b;
        if (abstractC9129n != null) {
            abstractC9129n.m30758d();
        }
    }

    /* renamed from: a */
    public final void m29701a(int i2, final InterfaceC8954b interfaceC8954b) {
        this.f25435i.setVisibility(0);
        this.f25434h.setVisibility(8);
        this.f25433g.setVisibility(8);
        if (this.f25430d) {
            this.f25434h.setVisibility(0);
            m29699f();
        }
        if (i2 == 0) {
            m29694a(this.f25431e);
            if (interfaceC8954b != null) {
                interfaceC8954b.mo29709a();
                return;
            }
            return;
        }
        this.f25429c = false;
        if (i2 < 0) {
            return;
        }
        AbstractC9129n abstractC9129n = new AbstractC9129n(i2 * 1000) { // from class: sg.bigo.ads.ad.interstitial.AdCountDownButton.2
            @Override // sg.bigo.ads.common.utils.AbstractC9129n
            /* renamed from: a */
            public final void mo29706a() {
                AdCountDownButton adCountDownButton = AdCountDownButton.this;
                adCountDownButton.m29694a(adCountDownButton.f25431e);
                InterfaceC8954b interfaceC8954b2 = interfaceC8954b;
                if (interfaceC8954b2 != null) {
                    interfaceC8954b2.mo29709a();
                }
                AdCountDownButton.m29697b(AdCountDownButton.this);
            }

            @Override // sg.bigo.ads.common.utils.AbstractC9129n
            /* renamed from: a */
            public final void mo29707a(long j2) {
                if (AdCountDownButton.this.f25431e) {
                    return;
                }
                AdCountDownButton.this.m29696b(j2);
            }
        };
        this.f25428b = abstractC9129n;
        abstractC9129n.m30757c();
    }

    /* renamed from: a */
    public final void m29702a(long j2) {
        if (this.f25431e) {
            m29696b(j2);
        }
    }

    /* renamed from: b */
    public final void m29703b() {
        AbstractC9129n abstractC9129n = this.f25428b;
        if (abstractC9129n == null || !abstractC9129n.m30759e()) {
            return;
        }
        this.f25428b.m30757c();
    }

    /* renamed from: c */
    public final void m29704c() {
        AbstractC9129n abstractC9129n = this.f25428b;
        if (abstractC9129n != null) {
            abstractC9129n.m30756b();
        }
        this.f25429c = true;
        m29694a(false);
    }

    /* renamed from: d */
    public final void m29705d() {
        AbstractC9129n abstractC9129n = this.f25428b;
        if (abstractC9129n != null) {
            abstractC9129n.m30756b();
        }
        this.f25429c = true;
        this.f25431e = true;
        m29694a(true);
    }

    public void setOnCloseListener(final InterfaceC8953a interfaceC8953a) {
        View view = this.f25433g;
        if (view == null) {
            return;
        }
        if (interfaceC8953a == null) {
            view.setOnClickListener(null);
        } else {
            view.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.AdCountDownButton.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    interfaceC8953a.mo29708a();
                }
            });
        }
    }

    public void setShowCloseButtonInCountdown(boolean z) {
        this.f25430d = z;
        if (z) {
            this.f25435i.setPadding(C9120e.m30723a(getContext(), 2), 0, 0, 0);
        } else {
            this.f25435i.setPadding(0, 0, 0, 0);
        }
    }

    public void setTakeoverTickEvent(boolean z) {
        this.f25431e = z;
    }

    public void setWithUnit(boolean z) {
        this.f25432f = z;
    }
}
