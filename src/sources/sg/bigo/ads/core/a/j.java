package sg.bigo.ads.core.a;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.f;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    private static final long f19330c = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: b, reason: collision with root package name */
    private i f19332b;

    /* renamed from: d, reason: collision with root package name */
    private final sg.bigo.ads.common.f f19333d;

    /* renamed from: a, reason: collision with root package name */
    int f19331a = 0;

    /* renamed from: e, reason: collision with root package name */
    private final SparseArray<Map<String, Long>> f19334e = new SparseArray<>(3);

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<j> f19344a;

        /* renamed from: b, reason: collision with root package name */
        private final String f19345b;

        /* renamed from: c, reason: collision with root package name */
        private final long f19346c;

        /* renamed from: d, reason: collision with root package name */
        private final int f19347d;

        /* renamed from: e, reason: collision with root package name */
        private final int f19348e;

        public a(j jVar, String str, long j2, int i2, int i3) {
            this.f19344a = new WeakReference<>(jVar);
            this.f19345b = str;
            this.f19346c = j2;
            this.f19347d = i2;
            this.f19348e = i3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = this.f19344a.get();
            if (jVar != null) {
                j.a(jVar, this.f19345b, this.f19346c, this.f19347d, this.f19348e);
            }
        }
    }

    public j(i iVar, sg.bigo.ads.common.f fVar) {
        this.f19333d = fVar;
        this.f19332b = iVar;
    }

    static /* synthetic */ void a(j jVar, String str, int i2) {
        if (q.a((CharSequence) str)) {
            return;
        }
        synchronized (jVar.f19334e) {
            Map<String, Long> map = jVar.f19334e.get(i2);
            if (map != null) {
                map.remove(str);
            }
        }
    }

    static /* synthetic */ void a(j jVar, final String str, final long j2, final int i2, final int i3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.putOpt("tgt_pkg_name", str);
            jSONObject.putOpt("install_time", Long.valueOf(j2));
            jSONObject2.putOpt("inst_type", String.valueOf(i3));
            jSONObject.putOpt("log_extra", jSONObject2);
        } catch (JSONException unused) {
        }
        String jSONObject3 = jSONObject.toString();
        if (q.a((CharSequence) jSONObject3)) {
            return;
        }
        String a2 = sg.bigo.ads.common.utils.o.a(jSONObject3, jVar.f19332b.d());
        sg.bigo.ads.common.k.a.a("encrption clearData: ", a2);
        sg.bigo.ads.common.k.a.a("after decryption clearData: ", sg.bigo.ads.common.utils.o.b(a2, jVar.f19332b.d()));
        sg.bigo.ads.common.k.a.a("clearData key:", jVar.f19332b.d());
        if (q.a((CharSequence) a2)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cur_index", Integer.valueOf(jVar.f19332b.c()));
        hashMap.put("data", a2);
        jVar.f19333d.a(hashMap, new f.a() { // from class: sg.bigo.ads.core.a.j.2
            /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
                java.util.ConcurrentModificationException
                	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1043)
                	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:997)
                	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
                	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            @Override // sg.bigo.ads.common.f.a
            public final void a(
            /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
                java.util.ConcurrentModificationException
                	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1043)
                	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:997)
                	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
                	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                */

            @Override // sg.bigo.ads.common.f.a
            public final void a(String str2) {
                sg.bigo.ads.common.k.a.a(0, 3, "BigoAdInsR", str + ":" + j2 + ", ok.");
                j.a(j.this, str, i3);
                if (q.a((CharSequence) str2)) {
                    return;
                }
                String b2 = sg.bigo.ads.common.utils.o.b(str2, j.this.f19332b.d());
                if (q.a((CharSequence) b2)) {
                    return;
                }
                try {
                    sg.bigo.ads.common.k.a.a(0, 3, "BigoAdInsR", "Response data after sdk_report: ".concat(String.valueOf(b2)));
                    JSONObject jSONObject4 = new JSONObject(b2);
                    j.this.f19332b.a(jSONObject4.optInt("next_index"), jSONObject4.optString("next_key"));
                } catch (JSONException unused2) {
                }
            }
        });
    }

    static /* synthetic */ long b() {
        return f19330c;
    }

    static /* synthetic */ i b(j jVar) {
        return jVar.f19332b;
    }

    public final void a(final int i2, final String str, final long j2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    sg.bigo.ads.common.k.a.a(0, 3, "BigoAdInsR", "report disable, pkgName=" + str + ", unSupport installType=" + i2);
                    return;
                }
                if ((this.f19331a & 4) != 4) {
                    sg.bigo.ads.common.k.a.a(0, 3, "BigoAdInsR", "report replace disable, pkgName=".concat(String.valueOf(str)));
                    return;
                }
            } else if ((this.f19331a & 2) != 2) {
                sg.bigo.ads.common.k.a.a(0, 3, "BigoAdInsR", "report remove disable, pkgName=".concat(String.valueOf(str)));
                return;
            }
        } else if ((this.f19331a & 1) != 1) {
            sg.bigo.ads.common.k.a.a(0, 3, "BigoAdInsR", "report install disable, pkgName=".concat(String.valueOf(str)));
            return;
        }
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.a.j.1
            @Override // java.lang.Runnable
            public final void run() {
                if (q.a((CharSequence) str)) {
                    return;
                }
                synchronized (j.this.f19334e) {
                    Map map = (Map) j.this.f19334e.get(i2);
                    if (map == null || !map.containsKey(str)) {
                        if (map == null) {
                            map = new HashMap();
                            j.this.f19334e.put(i2, map);
                        }
                        map.put(str, Long.valueOf(j2));
                        j.a(j.this, str, j2, 0, i2);
                    }
                }
            }
        });
    }

    public final boolean a() {
        return (this.f19331a & 7) != 0;
    }
}
