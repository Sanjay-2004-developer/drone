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
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.settings.C3004o;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TTDislikeDialogDefault.java */
/* renamed from: com.bytedance.sdk.openadsdk.dislike.c */
/* loaded from: classes2.dex */
public class DialogC3057c extends TTDislikeDialogAbstract {

    /* renamed from: a */
    private TTDislikeListView f12505a;

    /* renamed from: b */
    private TTDislikeListView f12506b;

    /* renamed from: c */
    private RelativeLayout f12507c;

    /* renamed from: d */
    private View f12508d;

    /* renamed from: e */
    private b f12509e;

    /* renamed from: f */
    private b f12510f;

    /* renamed from: g */
    private a f12511g;

    /* renamed from: h */
    private String f12512h;

    /* renamed from: i */
    private String f12513i;

    /* renamed from: j */
    private List<FilterWord> f12514j;

    /* compiled from: TTDislikeDialogDefault.java */
    /* renamed from: com.bytedance.sdk.openadsdk.dislike.c$a */
    public interface a {
        /* renamed from: a */
        void mo17660a();

        /* renamed from: a */
        void mo17661a(int i2, FilterWord filterWord);

        /* renamed from: b */
        void mo17662b();

        /* renamed from: c */
        void mo17663c();

        /* renamed from: d */
        void mo17664d();
    }

    public DialogC3057c(Context context, String str, List<FilterWord> list) {
        super(context, C2535s.m13531f(context, "tt_dislikeDialog"));
        this.f12513i = str;
        this.f12514j = list;
    }

    /* renamed from: a */
    public void m17676a(String str, List<FilterWord> list) {
        b bVar = this.f12509e;
        if (bVar == null || this.f12514j == null || str == null) {
            return;
        }
        this.f12513i = str;
        this.f12514j = list;
        bVar.m17679a(list);
        setMaterialMeta(str, list);
    }

    /* renamed from: a */
    public void m17674a(a aVar) {
        this.f12511g = aVar;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            m17666a();
            m17667a(getContext());
            m17670b();
            setMaterialMeta(this.f12513i, this.f12514j);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    /* renamed from: a */
    public void m17675a(String str) {
        this.f12512h = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new C3058d().m17681a(getContext());
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public int[] getTTDislikeListViewIds() {
        return new int[]{C3174i.f13179bo, C3174i.f13180bp};
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(C3165ad.m18382c(getContext()) - 120, -2);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            m17673c();
        } catch (WindowManager.BadTokenException unused) {
            C2528l.m13476b("dislike bad token");
        }
    }

    /* renamed from: a */
    private void m17666a() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.y = 50;
            window.setAttributes(attributes);
        }
    }

    /* renamed from: b */
    private void m17670b() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (DialogC3057c.this.f12511g != null) {
                    DialogC3057c.this.f12511g.mo17662b();
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (DialogC3057c.this.f12511g != null) {
                    DialogC3057c.this.f12511g.mo17663c();
                }
            }
        });
        b bVar = new b(getLayoutInflater(), this.f12514j);
        this.f12509e = bVar;
        this.f12505a.setAdapter((ListAdapter) bVar);
        b bVar2 = new b(getLayoutInflater(), new ArrayList());
        this.f12510f = bVar2;
        bVar2.m17680a(false);
        this.f12506b.setAdapter((ListAdapter) this.f12510f);
    }

    /* renamed from: a */
    private void m17667a(Context context) {
        this.f12507c = (RelativeLayout) findViewById(C3174i.f13175bk);
        this.f12508d = findViewById(C3174i.f13178bn);
        TextView textView = (TextView) findViewById(C3174i.f13176bl);
        TextView textView2 = (TextView) findViewById(C3174i.f13177bm);
        PAGTextView pAGTextView = (PAGTextView) findViewById(C3174i.f13189by);
        textView.setText(C2535s.m13523a(getContext(), "tt_dislike_header_tv_back"));
        textView2.setText(C2535s.m13523a(getContext(), "tt_dislike_header_tv_title"));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC3057c.this.m17673c();
                if (DialogC3057c.this.f12511g != null) {
                    DialogC3057c.this.f12511g.mo17664d();
                }
            }
        });
        if (pAGTextView != null) {
            pAGTextView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogC3057c.this.f12511g.mo17660a();
                }
            });
        }
        TTDislikeListView tTDislikeListView = (TTDislikeListView) findViewById(C3174i.f13179bo);
        this.f12505a = tTDislikeListView;
        tTDislikeListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.5
            /* JADX WARN: Type inference failed for: r1v6, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                try {
                    FilterWord filterWord = (FilterWord) adapterView.getAdapter().getItem(i2);
                    if (filterWord.hasSecondOptions()) {
                        DialogC3057c.this.m17668a(filterWord);
                        if (DialogC3057c.this.f12511g != null) {
                            DialogC3057c.this.f12511g.mo17661a(i2, filterWord);
                            return;
                        }
                        return;
                    }
                } catch (Throwable unused) {
                }
                if (DialogC3057c.this.f12511g != null) {
                    try {
                        DialogC3057c.this.f12511g.mo17661a(i2, (FilterWord) DialogC3057c.this.f12514j.get(i2));
                    } catch (Throwable unused2) {
                    }
                }
                DialogC3057c.this.dismiss();
            }
        });
        this.f12505a.setClosedListenerKey(this.f12512h);
        TTDislikeListView tTDislikeListView2 = (TTDislikeListView) findViewById(C3174i.f13180bp);
        this.f12506b = tTDislikeListView2;
        tTDislikeListView2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.bytedance.sdk.openadsdk.dislike.c.6
            /* JADX WARN: Type inference failed for: r1v1, types: [android.widget.Adapter] */
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
                if (DialogC3057c.this.f12511g != null) {
                    try {
                        DialogC3057c.this.f12511g.mo17661a(i2, (FilterWord) adapterView.getAdapter().getItem(i2));
                    } catch (Throwable unused) {
                    }
                }
                DialogC3057c.this.dismiss();
            }
        });
        this.f12506b.setClosedListenerKey(this.f12512h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m17673c() {
        RelativeLayout relativeLayout = this.f12507c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        View view = this.f12508d;
        if (view != null) {
            view.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView = this.f12505a;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(0);
        }
        b bVar = this.f12510f;
        if (bVar != null) {
            bVar.m17678a();
        }
        TTDislikeListView tTDislikeListView2 = this.f12506b;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17668a(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        b bVar = this.f12510f;
        if (bVar != null) {
            bVar.m17679a(filterWord.getOptions());
        }
        RelativeLayout relativeLayout = this.f12507c;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        View view = this.f12508d;
        if (view != null) {
            view.setVisibility(0);
        }
        TTDislikeListView tTDislikeListView = this.f12505a;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView2 = this.f12506b;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(0);
        }
    }

    /* compiled from: TTDislikeDialogDefault.java */
    /* renamed from: com.bytedance.sdk.openadsdk.dislike.c$b */
    public static class b extends BaseAdapter {

        /* renamed from: a */
        private boolean f12521a = true;

        /* renamed from: b */
        private final List<FilterWord> f12522b;

        /* renamed from: c */
        private final LayoutInflater f12523c;

        @Override // android.widget.Adapter
        public long getItemId(int i2) {
            return i2;
        }

        public b(LayoutInflater layoutInflater, List<FilterWord> list) {
            this.f12522b = list;
            this.f12523c = layoutInflater;
        }

        /* renamed from: a */
        public void m17680a(boolean z) {
            this.f12521a = z;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<FilterWord> list = this.f12522b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i2) {
            return this.f12522b.get(i2);
        }

        @Override // android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View view2;
            a aVar;
            if (view == null) {
                aVar = new a();
                view2 = m17677a(this.f12523c.getContext());
                aVar.f12524a = (TextView) view2.findViewById(C3174i.f13181bq);
                aVar.f12525b = (ImageView) view2.findViewById(C3174i.f13182br);
                view2.setTag(aVar);
            } else {
                view2 = view;
                aVar = (a) view.getTag();
            }
            FilterWord filterWord = this.f12522b.get(i2);
            aVar.f12524a.setText(filterWord.getName());
            if (C3004o.m16961aj().mo16852T()) {
                aVar.f12524a.setBackgroundResource(C2535s.m13529d(this.f12523c.getContext(), "tt_dislike_middle_seletor"));
            } else if (i2 != this.f12522b.size() - 1) {
                aVar.f12524a.setBackgroundResource(C2535s.m13529d(this.f12523c.getContext(), "tt_dislike_middle_seletor"));
            } else {
                aVar.f12524a.setBackgroundResource(C2535s.m13529d(this.f12523c.getContext(), "tt_dislike_bottom_seletor"));
            }
            if (this.f12521a && i2 == 0) {
                aVar.f12524a.setBackgroundResource(C2535s.m13529d(this.f12523c.getContext(), "tt_dislike_top_seletor"));
            }
            if (filterWord.hasSecondOptions()) {
                aVar.f12525b.setVisibility(0);
            } else {
                aVar.f12525b.setVisibility(8);
            }
            return view2;
        }

        /* renamed from: a */
        private View m17677a(Context context) {
            PAGFrameLayout pAGFrameLayout = new PAGFrameLayout(context);
            pAGFrameLayout.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            PAGTextView pAGTextView = new PAGTextView(context);
            pAGTextView.setId(C3174i.f13181bq);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C3165ad.m18372b(context, 44.0f));
            layoutParams.gravity = 17;
            pAGTextView.setLayoutParams(layoutParams);
            pAGTextView.setGravity(17);
            pAGTextView.setTextColor(Color.parseColor("#FF4A4A4A"));
            pAGTextView.setTextSize(16.0f);
            PAGImageView pAGImageView = new PAGImageView(context);
            pAGImageView.setId(C3174i.f13182br);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C3165ad.m18372b(context, 44.0f), C3165ad.m18372b(context, 44.0f));
            layoutParams2.gravity = 8388629;
            pAGImageView.setLayoutParams(layoutParams2);
            pAGImageView.setRotation(180.0f);
            pAGImageView.setScaleType(ImageView.ScaleType.CENTER);
            pAGImageView.setImageResource(C2535s.m13529d(context, "tt_lefterbackicon_titlebar_press_wrapper"));
            pAGFrameLayout.addView(pAGTextView);
            pAGFrameLayout.addView(pAGImageView);
            return pAGFrameLayout;
        }

        /* renamed from: a */
        public void m17679a(List<FilterWord> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            this.f12522b.clear();
            this.f12522b.addAll(list);
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public void m17678a() {
            this.f12522b.clear();
            notifyDataSetChanged();
        }

        /* compiled from: TTDislikeDialogDefault.java */
        /* renamed from: com.bytedance.sdk.openadsdk.dislike.c$b$a */
        private static class a {

            /* renamed from: a */
            TextView f12524a;

            /* renamed from: b */
            ImageView f12525b;

            private a() {
            }
        }
    }
}
