package com.iab.omid.library.bigosg.h.a;

import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.g.a;
import com.iab.omid.library.bigosg.h.a.b;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class e extends a {
    public e(b.InterfaceC0198b interfaceC0198b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0198b, hashSet, jSONObject, j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.bigosg.h.a.b, android.os.AsyncTask
    /* renamed from: a */
    public final void onPostExecute(String str) {
        com.iab.omid.library.bigosg.c.a a2 = com.iab.omid.library.bigosg.c.a.a();
        if (a2 != null) {
            for (l lVar : Collections.unmodifiableCollection(a2.f8259a)) {
                if (this.f8320a.contains(lVar.f8246f)) {
                    com.iab.omid.library.bigosg.g.a aVar = lVar.f8243c;
                    if (this.f8322c >= aVar.f8297e && aVar.f8296d != a.EnumC0197a.f8300c) {
                        aVar.f8296d = a.EnumC0197a.f8300c;
                        com.iab.omid.library.bigosg.c.e.a().b(aVar.c(), str);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ String doInBackground(Object[] objArr) {
        return this.f8321b.toString();
    }
}
