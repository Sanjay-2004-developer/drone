package com.iab.omid.library.adcolony.walking.p292a;

import android.text.TextUtils;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.p288b.C6467a;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.adcolony.walking.a.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6498f extends AbstractAsyncTaskC6493a {
    public AsyncTaskC6498f(AbstractAsyncTaskC6494b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m18971b(String str) {
        C6467a m18795a = C6467a.m18795a();
        if (m18795a != null) {
            for (C6465a c6465a : m18795a.m18797b()) {
                if (((AbstractAsyncTaskC6493a) this).f13587a.contains(c6465a.getAdSessionId())) {
                    c6465a.getAdSessionStatePublisher().m18908a(str, this.f13589c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6479b.m18871b(this.f13588b, this.f13593d.mo18965b())) {
            return null;
        }
        this.f13593d.mo18964a(this.f13588b);
        return this.f13588b.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.adcolony.walking.p292a.AbstractAsyncTaskC6494b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m18971b(str);
        }
        super.onPostExecute(str);
    }
}
