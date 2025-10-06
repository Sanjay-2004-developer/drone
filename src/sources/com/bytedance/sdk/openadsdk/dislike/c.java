package com.bytedance.sdk.openadsdk.dislike;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TTDislikeDialogDefault.java */
/* loaded from: classes2.dex */
public class c extends TTDislikeDialogAbstract {

    /* renamed from: a, reason: collision with root package name */
    private TTDislikeListView f7226a;

    /* renamed from: b, reason: collision with root package name */
    private TTDislikeListView f7227b;

    /* renamed from: c, reason: collision with root package name */
    private RelativeLayout f7228c;

    /* renamed from: d, reason: collision with root package name */
    private View f7229d;

    /* renamed from: e, reason: collision with root package name */
    private b f7230e;

    /* renamed from: f, reason: collision with root package name */
    private b f7231f;

    /* renamed from: g, reason: collision with root package name */
    private a f7232g;

    /* renamed from: h, reason: collision with root package name */
    private String f7233h;

    /* renamed from: i, reason: collision with root package name */
    private String f7234i;

    /* renamed from: j, reason: collision with root package name */
    private List<FilterWord> f7235j;

    /* compiled from: TTDislikeDialogDefault.java */
    public interface a {
        void a();

        void a(int i2, FilterWord filterWord);

        void b();

        void c();

        void d();
    }

    public c(Context context, String str, List<FilterWord> list) {
        super(context, s.f(context, "tt_dislikeDialog"));
        this.f7234i = str;
        this.f7235j = list;
    }

    public void a(String str, List<FilterWord> list) {
        b bVar = this.f7230e;
        if (bVar == null || this.f7235j == null || str == null) {
            return;
        }
        this.f7234i = str;
        this.f7235j = list;
        bVar.a(list);
        setMaterialMeta(str, list);
    }

    public void a(a aVar) {
        this.f7232g = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            a();
            a(getContext());
            b();
            setMaterialMeta(this.f7234i, this.f7235j);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    public void a(String str) {
        this.f7233h = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new d().a(getContext());
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public int[] getTTDislikeListViewIds() {
        return new int[]{i.bo, i.bp};
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(ad.c(getContext()) - 120, -2);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            c();
        } catch (WindowManager.BadTokenException unused) {
            l.b("dislike bad token");
        }
    }

    private void a() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.y = 50;
            window.setAttributes(attributes);
        }
    }

    private void b() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (c.this.f7232g != null) {
                    c.this.f7232g.b();
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (c.this.f7232g != null) {
                    c.this.f7232g.c();
                }
            }
        });
        b bVar = new b(getLayoutInflater(), this.f7235j);
        this.f7230e = bVar;
        this.f7226a.setAdapter((ListAdapter) bVar);
        b bVar2 = new b(getLayoutInflater(), new ArrayList());
        this.f7231f = bVar2;
        bVar2.a(false);
        this.f7227b.setAdapter((ListAdapter) this.f7231f);
    }

    private void a(Context context) {
        this.f7228c = (RelativeLayout) findViewById(i.bk);
        this.f7229d = findViewById(i.bn);
        TextView textView = (TextView) findViewById(i.bl);
        TextView textView2 = (TextView) findViewById(i.bm);
        PAGTextView pAGTextView = (PAGTextView) findViewById(i.by);
        textView.setText(s.a(getContext(), "tt_dislike_header_tv_back"));
        textView2.setText(s.a(getContext(), "tt_dislike_header_tv_title"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.c();
                if (c.this.f7232g != null) {
                    c.this.f7232g.d();
                }
            }
        });
        if (pAGTextView != null) {
            pAGTextView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    c.this.f7232g.a();
                }
            });
        }
        TTDislikeListView tTDislikeListView = (TTDislikeListView) findViewById(i.bo);
        this.f7226a = tTDislikeListView;
        tTDislikeListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.5
            /* JADX WARN: Type inference failed for: r1v6, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                try {
                    FilterWord filterWord = (FilterWord) adapterView.getAdapter().getItem(i2);
                    if (filterWord.hasSecondOptions()) {
                        c.this.a(filterWord);
                        if (c.this.f7232g != null) {
                            c.this.f7232g.a(i2, filterWord);
                            return;
                        }
                        return;
                    }
                } catch (Throwable unused) {
                }
                if (c.this.f7232g != null) {
                    try {
                        c.this.f7232g.a(i2, (FilterWord) c.this.f7235j.get(i2));
                    } catch (Throwable unused2) {
                    }
                }
                c.this.dismiss();
            }
        });
        this.f7226a.setClosedListenerKey(this.f7233h);
        TTDislikeListView tTDislikeListView2 = (TTDislikeListView) findViewById(i.bp);
        this.f7227b = tTDislikeListView2;
        tTDislikeListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.6
            /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                if (c.this.f7232g != null) {
                    try {
                        c.this.f7232g.a(i2, (FilterWord) adapterView.getAdapter().getItem(i2));
                    } catch (Throwable unused) {
                    }
                }
                c.this.dismiss();
            }
        });
        this.f7227b.setClosedListenerKey(this.f7233h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        RelativeLayout relativeLayout = this.f7228c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        View view = this.f7229d;
        if (view != null) {
            view.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView = this.f7226a;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(0);
        }
        b bVar = this.f7231f;
        if (bVar != null) {
            bVar.a();
        }
        TTDislikeListView tTDislikeListView2 = this.f7227b;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        b bVar = this.f7231f;
        if (bVar != null) {
            bVar.a(filterWord.getOptions());
        }
        RelativeLayout relativeLayout = this.f7228c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        View view = this.f7229d;
        if (view != null) {
            view.setVisibility(0);
        }
        TTDislikeListView tTDislikeListView = this.f7226a;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView2 = this.f7227b;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(0);
        }
    }

    /* compiled from: TTDislikeDialogDefault.java */
    public static class b extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7242a = true;

        /* renamed from: b, reason: collision with root package name */
        private final List<FilterWord> f7243b;

        /* renamed from: c, reason: collision with root package name */
        private final LayoutInflater f7244c;

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        public b(LayoutInflater layoutInflater, List<FilterWord> list) {
            this.f7243b = list;
            this.f7244c = layoutInflater;
        }

        public void a(boolean z) {
            this.f7242a = z;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<FilterWord> list = this.f7243b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i2) {
            return this.f7243b.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View view2;
            a aVar;
            if (view == null) {
                aVar = new a();
                view2 = a(this.f7244c.getContext());
                aVar.f7245a = (TextView) view2.findViewById(i.bq);
                aVar.f7246b = (ImageView) view2.findViewById(i.br);
                view2.setTag(aVar);
            } else {
                view2 = view;
                aVar = (a) view.getTag();
            }
            FilterWord filterWord = this.f7243b.get(i2);
            aVar.f7245a.setText(filterWord.getName());
            if (o.aj().T()) {
                aVar.f7245a.setBackgroundResource(s.d(this.f7244c.getContext(), "tt_dislike_middle_seletor"));
            } else if (i2 != this.f7243b.size() - 1) {
                aVar.f7245a.setBackgroundResource(s.d(this.f7244c.getContext(), "tt_dislike_middle_seletor"));
            } else {
                aVar.f7245a.setBackgroundResource(s.d(this.f7244c.getContext(), "tt_dislike_bottom_seletor"));
            }
            if (this.f7242a && i2 == 0) {
                aVar.f7245a.setBackgroundResource(s.d(this.f7244c.getContext(), "tt_dislike_top_seletor"));
            }
            if (filterWord.hasSecondOptions()) {
                aVar.f7246b.setVisibility(0);
            } else {
                aVar.f7246b.setVisibility(8);
            }
            return view2;
        }

        private View a(Context context) {
            PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
            pAGFrameLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            PAGTextView pAGTextView = new PAGTextView(context);
            pAGTextView.setId(i.bq);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ad.b(context, 44.0f));
            layoutParams.gravity = 17;
            pAGTextView.setLayoutParams(layoutParams);
            pAGTextView.setGravity(17);
            pAGTextView.setTextColor(Color.parseColor("#FF4A4A4A"));
            pAGTextView.setTextSize(16.0f);
            PAGImageView pAGImageView = new PAGImageView(context);
            pAGImageView.setId(i.br);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ad.b(context, 44.0f), ad.b(context, 44.0f));
            layoutParams2.gravity = 8388629;
            pAGImageView.setLayoutParams(layoutParams2);
            pAGImageView.setRotation(180.0f);
            pAGImageView.setScaleType(ImageView.ScaleType.CENTER);
            pAGImageView.setImageResource(s.d(context, "tt_lefterbackicon_titlebar_press_wrapper"));
            pAGFrameLayout.addView(pAGTextView);
            pAGFrameLayout.addView(pAGImageView);
            return pAGFrameLayout;
        }

        public void a(List<FilterWord> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f7243b.clear();
            this.f7243b.addAll(list);
            notifyDataSetChanged();
        }

        public void a() {
            this.f7243b.clear();
            notifyDataSetChanged();
        }

        /* compiled from: TTDislikeDialogDefault.java */
        private static class a {

            /* renamed from: a, reason: collision with root package name */
            TextView f7245a;

            /* renamed from: b, reason: collision with root package name */
            ImageView f7246b;

            private a() {
            }
        }
    }
}
