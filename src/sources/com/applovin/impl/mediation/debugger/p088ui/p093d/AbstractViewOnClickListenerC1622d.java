package com.applovin.impl.mediation.debugger.p088ui.p093d;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.impl.sdk.utils.C1798g;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.impl.mediation.debugger.ui.d.d */
/* loaded from: classes.dex */
public abstract class AbstractViewOnClickListenerC1622d extends BaseAdapter implements View.OnClickListener {

    /* renamed from: E */
    protected Context f5604E;
    private List<C1621c> asJ = new ArrayList();
    private Map<Integer, Integer> asK = new HashMap();
    private a asL;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.d.d$a */
    public interface a {
        void onClick(C1619a c1619a, C1621c c1621c);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    /* renamed from: gg */
    protected abstract int mo6752gg(int i2);

    /* renamed from: gh */
    protected abstract C1621c mo6753gh(int i2);

    /* renamed from: gi */
    protected abstract List<C1621c> mo6754gi(int i2);

    /* renamed from: tM */
    protected abstract int mo6758tM();

    /* renamed from: xa */
    protected C1621c mo8038xa() {
        return null;
    }

    protected AbstractViewOnClickListenerC1622d(Context context) {
        this.f5604E = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m8035a(a aVar) {
        this.asL = aVar;
    }

    /* renamed from: wZ */
    public void m8037wZ() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mediation.debugger.ui.d.d$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AbstractViewOnClickListenerC1622d.this.notifyDataSetChanged();
            }
        });
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i2) {
        return getItem(i2).isEnabled();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return C1621c.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i2) {
        return getItem(i2).m8012wS();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.asJ.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: go, reason: merged with bridge method [inline-methods] */
    public C1621c getItem(int i2) {
        return this.asJ.get(i2);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        int i2;
        this.asJ = new ArrayList();
        int mo6758tM = mo6758tM();
        this.asK = new HashMap(mo6758tM);
        C1621c mo8038xa = mo8038xa();
        if (mo8038xa != null) {
            this.asJ.add(mo8038xa);
            i2 = 1;
        } else {
            i2 = 0;
        }
        for (int i3 = 0; i3 < mo6758tM; i3++) {
            int mo6752gg = mo6752gg(i3);
            if (mo6752gg != 0) {
                this.asJ.add(mo6753gh(i3));
                this.asJ.addAll(mo6754gi(i3));
                this.asK.put(Integer.valueOf(i3), Integer.valueOf(i2));
                i2 += mo6752gg + 1;
            }
        }
        this.asJ.add(new C1623e(""));
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        C1620b c1620b;
        C1621c item = getItem(i2);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(item.m8013wT(), viewGroup, false);
            c1620b = new C1620b();
            c1620b.asq = (TextView) view.findViewById(R.id.text1);
            c1620b.asr = (TextView) view.findViewById(R.id.text2);
            c1620b.imageView = (ImageView) view.findViewById(C1872R.id.imageView);
            c1620b.ass = (ImageView) view.findViewById(C1872R.id.detailImageView);
            view.setTag(c1620b);
            view.setOnClickListener(this);
            view.setBackground(m8034q(view));
        } else {
            c1620b = (C1620b) view.getTag();
        }
        c1620b.m8006fx(i2);
        c1620b.m8005a(item);
        view.setEnabled(item.isEnabled());
        return view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C1620b c1620b = (C1620b) view.getTag();
        C1621c m8008wR = c1620b.m8008wR();
        C1619a m8033gp = m8033gp(c1620b.m8007il());
        a aVar = this.asL;
        if (aVar == null || m8033gp == null) {
            return;
        }
        aVar.onClick(m8033gp, m8008wR);
    }

    /* renamed from: gp */
    private C1619a m8033gp(int i2) {
        for (int i3 = 0; i3 < mo6758tM(); i3++) {
            Integer num = this.asK.get(Integer.valueOf(i3));
            if (num != null) {
                if (i2 <= num.intValue() + mo6752gg(i3)) {
                    return new C1619a(i3, i2 - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    /* renamed from: q */
    private Drawable m8034q(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(C1798g.m9647a(C1872R.color.applovin_sdk_highlightListItemColor, this.f5604E));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }
}
