package sg.bigo.ads.ad.interstitial;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import sg.bigo.ads.R;

/* loaded from: classes4.dex */
public class AdCountDownButton extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f17710a;

    /* renamed from: b, reason: collision with root package name */
    sg.bigo.ads.common.utils.n f17711b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f17712c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f17713d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f17714e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f17715f;

    /* renamed from: g, reason: collision with root package name */
    private View f17716g;

    /* renamed from: h, reason: collision with root package name */
    private View f17717h;

    /* renamed from: i, reason: collision with root package name */
    private TextView f17718i;

    public interface a {
        void a();
    }

    public interface b {
        void a();
    }

    public AdCountDownButton(Context context) {
        this(context, null);
    }

    public AdCountDownButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdCountDownButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17712c = true;
        this.f17713d = false;
        this.f17715f = false;
        this.f17710a = context;
        setClickable(true);
        TypedArray typedArray = null;
        try {
            typedArray = getContext().obtainStyledAttributes(attributeSet, R.styleable.AdCountDownButton);
            sg.bigo.ads.common.utils.a.a(context, typedArray.getResourceId(R.styleable.AdCountDownButton_customLayout, 0), this, true);
            this.f17716g = findViewById(R.id.btn_close);
            this.f17717h = findViewById(R.id.view_stroke);
            this.f17718i = (TextView) findViewById(R.id.text_countdown);
        } finally {
            if (typedArray != null) {
                typedArray.recycle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        e();
        this.f17718i.setVisibility(z ? 0 : 8);
        this.f17717h.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(long j2) {
        this.f17718i.setText(sg.bigo.ads.common.utils.q.a("%d".concat(this.f17715f ? ApsMetricsDataMap.APSMETRICS_FIELD_SDK : ""), Integer.valueOf(Math.round(j2 / 1000.0f))));
    }

    static /* synthetic */ boolean b(AdCountDownButton adCountDownButton) {
        adCountDownButton.f17712c = true;
        return true;
    }

    private void e() {
        this.f17716g.setVisibility(0);
        this.f17716g.setClickable(true);
        this.f17716g.animate().alpha(1.0f).setDuration(200L).start();
    }

    private void f() {
        this.f17716g.setVisibility(0);
        this.f17716g.setAlpha(0.2f);
        this.f17716g.setClickable(false);
    }

    public final void a() {
        sg.bigo.ads.common.utils.n nVar = this.f17711b;
        if (nVar != null) {
            nVar.d();
        }
    }

    public final void a(int i2, final b bVar) {
        this.f17718i.setVisibility(0);
        this.f17717h.setVisibility(8);
        this.f17716g.setVisibility(8);
        if (this.f17713d) {
            this.f17717h.setVisibility(0);
            f();
        }
        if (i2 == 0) {
            a(this.f17714e);
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        this.f17712c = false;
        if (i2 < 0) {
            return;
        }
        sg.bigo.ads.common.utils.n nVar = new sg.bigo.ads.common.utils.n(i2 * 1000) { // from class: sg.bigo.ads.ad.interstitial.AdCountDownButton.2
            @Override // sg.bigo.ads.common.utils.n
            public final void a() {
                AdCountDownButton adCountDownButton = AdCountDownButton.this;
                adCountDownButton.a(adCountDownButton.f17714e);
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a();
                }
                AdCountDownButton.b(AdCountDownButton.this);
            }

            @Override // sg.bigo.ads.common.utils.n
            public final void a(long j2) {
                if (AdCountDownButton.this.f17714e) {
                    return;
                }
                AdCountDownButton.this.b(j2);
            }
        };
        this.f17711b = nVar;
        nVar.c();
    }

    public final void a(long j2) {
        if (this.f17714e) {
            b(j2);
        }
    }

    public final void b() {
        sg.bigo.ads.common.utils.n nVar = this.f17711b;
        if (nVar == null || !nVar.e()) {
            return;
        }
        this.f17711b.c();
    }

    public final void c() {
        sg.bigo.ads.common.utils.n nVar = this.f17711b;
        if (nVar != null) {
            nVar.b();
        }
        this.f17712c = true;
        a(false);
    }

    public final void d() {
        sg.bigo.ads.common.utils.n nVar = this.f17711b;
        if (nVar != null) {
            nVar.b();
        }
        this.f17712c = true;
        this.f17714e = true;
        a(true);
    }

    public void setOnCloseListener(final a aVar) {
        View view = this.f17716g;
        if (view == null) {
            return;
        }
        if (aVar == null) {
            view.setOnClickListener(null);
        } else {
            view.setOnClickListener(new View.OnClickListener() { // from class: sg.bigo.ads.ad.interstitial.AdCountDownButton.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    aVar.a();
                }
            });
        }
    }

    public void setShowCloseButtonInCountdown(boolean z) {
        this.f17713d = z;
        if (z) {
            this.f17718i.setPadding(sg.bigo.ads.common.utils.e.a(getContext(), 2), 0, 0, 0);
        } else {
            this.f17718i.setPadding(0, 0, 0, 0);
        }
    }

    public void setTakeoverTickEvent(boolean z) {
        this.f17714e = z;
    }

    public void setWithUnit(boolean z) {
        this.f17715f = z;
    }
}
