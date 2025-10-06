package com.iab.omid.library.bigosg.h.a;

import android.text.TextUtils;
import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.g.a;
import com.iab.omid.library.bigosg.h.a.b;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class f extends a {
    public f(b.InterfaceC0198b interfaceC0198b, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(interfaceC0198b, hashSet, jSONObject, j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.bigosg.h.a.b, android.os.AsyncTask
    /* renamed from: a */
    public final void onPostExecute(String str) {
        com.iab.omid.library.bigosg.c.a a2;
        if (!TextUtils.isEmpty(str) && (a2 = com.iab.omid.library.bigosg.c.a.a()) != null) {
            for (l lVar : Collections.unmodifiableCollection(a2.f8259a)) {
                if (this.f8320a.contains(lVar.f8246f)) {
                    com.iab.omid.library.bigosg.g.a aVar = lVar.f8243c;
                    if (this.f8322c >= aVar.f8297e) {
                        aVar.f8296d = a.EnumC0197a.f8299b;
                        com.iab.omid.library.bigosg.c.e.a().b(aVar.c(), str);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ String doInBackground(Object[] objArr) {
        if (com.iab.omid.library.bigosg.e.b.b(this.f8321b, this.f8324e.a())) {
            return null;
        }
        this.f8324e.a(this.f8321b);
        return this.f8321b.toString();
    }
}
