package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.foundation.tools.C7728c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.objectweb.asm.Opcodes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT;
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD;
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private int dataEnd;
    private final Map<String, InterfaceC7708a> encoderMap;
    private C7738m fastBuffer;
    private int invalidBytes;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;
    private static final int[] TYPE_SIZE = {0, 1, 4, 4, 8, 8};
    private static final byte[] EMPTY_ARRAY = new byte[0];
    private final InterfaceC7709b logger = C7739n.f21186a;
    private final Map<String, C7728c.b> data = new HashMap();
    private final ArrayList<C7710c> invalids = new ArrayList<>();
    private boolean autoCommit = true;
    private final Executor executor = new ExecutorC7741p();

    /* renamed from: com.mbridge.msdk.foundation.tools.FastKV$a */
    public interface InterfaceC7708a<T> {
        /* renamed from: a */
        T mo26183a(byte[] bArr, int i2, int i3);

        /* renamed from: a */
        String mo26184a();

        /* renamed from: a */
        byte[] mo26185a(T t);
    }

    /* renamed from: com.mbridge.msdk.foundation.tools.FastKV$b */
    public interface InterfaceC7709b {
        /* renamed from: a */
        void mo26186a(String str, Exception exc);

        /* renamed from: a */
        void mo26187a(String str, String str2);

        /* renamed from: b */
        void mo26188b(String str, Exception exc);
    }

    private long shiftCheckSum(long j2, int i2) {
        int i3 = (i2 & 7) << 3;
        return (j2 >>> (64 - i3)) | (j2 << i3);
    }

    static {
        int m26328b = C7724am.m26328b();
        PAGE_SIZE = m26328b;
        int max = Math.max(m26328b << 1, 16384);
        DOUBLE_LIMIT = max;
        TRUNCATE_THRESHOLD = max << 1;
    }

    FastKV(String str, String str2, InterfaceC7708a[] interfaceC7708aArr, int i2) {
        this.path = str;
        this.name = str2;
        this.writingMode = i2;
        HashMap hashMap = new HashMap();
        hashMap.put("StringSet", C7721aj.f21116a);
        if (interfaceC7708aArr != null && interfaceC7708aArr.length > 0) {
            for (InterfaceC7708a interfaceC7708a : interfaceC7708aArr) {
                String mo26184a = interfaceC7708a.mo26184a();
                if (hashMap.containsKey(mo26184a)) {
                    error("duplicate encoder tag:" + mo26184a);
                } else {
                    hashMap.put(mo26184a, interfaceC7708a);
                }
            }
        }
        this.encoderMap = hashMap;
        loadData();
    }

    private synchronized void loadData() {
        long nanoTime = System.nanoTime();
        if (!loadFromCFile() && this.writingMode == 0) {
            loadFromABFile();
        }
        if (this.fastBuffer == null) {
            this.fastBuffer = new C7738m(PAGE_SIZE);
        }
        if (this.logger != null) {
            info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - nanoTime) / 1000000) + " ms");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192 A[Catch: Exception -> 0x01b4, TryCatch #0 {Exception -> 0x01b4, blocks: (B:3:0x0038, B:5:0x003e, B:8:0x0046, B:10:0x0064, B:13:0x0075, B:16:0x0092, B:17:0x009d, B:20:0x00b0, B:23:0x00b4, B:25:0x00d2, B:27:0x00db, B:29:0x00fb, B:31:0x0101, B:35:0x010e, B:38:0x0114, B:41:0x012b, B:43:0x0131, B:45:0x014a, B:46:0x0157, B:48:0x0173, B:50:0x0179, B:52:0x0192, B:58:0x008d, B:59:0x0072, B:61:0x019c, B:63:0x01a6), top: B:2:0x0038, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loadFromABFile() {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.loadFromABFile():void");
    }

    private void tryBlockingIO(File file, File file2) {
        try {
            if (loadWithBlockingIO(file)) {
                return;
            }
        } catch (IOException e2) {
            warning(e2);
        }
        clearData();
        try {
            if (loadWithBlockingIO(file2)) {
                return;
            }
        } catch (IOException e3) {
            warning(e3);
        }
        clearData();
    }

    private boolean isABFileEqual() {
        C7738m c7738m = new C7738m(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(c7738m.f21183a, 0, this.dataEnd);
        byte[] bArr = this.fastBuffer.f21183a;
        byte[] bArr2 = c7738m.f21183a;
        for (int i2 = 0; i2 < this.dataEnd; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean loadFromCFile() {
        File file = new File(this.path, this.name + C_SUFFIX);
        File file2 = new File(this.path, this.name + TEMP_SUFFIX);
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (loadWithBlockingIO(file)) {
                    if (this.writingMode != 0) {
                        return false;
                    }
                    if (writeToABFile(this.fastBuffer)) {
                        info("recover from c file");
                        try {
                            deleteCFiles();
                            return true;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            error(e);
                            return z;
                        }
                    }
                    this.writingMode = 1;
                    return false;
                }
                clearData();
                deleteCFiles();
                return false;
            }
            if (this.writingMode == 0) {
                return false;
            }
            File file3 = new File(this.path, this.name + A_SUFFIX);
            File file4 = new File(this.path, this.name + B_SUFFIX);
            if (!file3.exists() || !file4.exists()) {
                return false;
            }
            tryBlockingIO(file3, file4);
            return false;
        } catch (Exception e3) {
            e = e3;
        }
    }

    private boolean loadWithBlockingIO(File file) throws IOException {
        C7738m c7738m;
        long length = file.length();
        if (length != 0 && length <= IjkMediaMeta.AV_CH_STEREO_LEFT) {
            int i2 = (int) length;
            int newCapacity = getNewCapacity(PAGE_SIZE, i2);
            C7738m c7738m2 = this.fastBuffer;
            if (c7738m2 != null && c7738m2.f21183a.length == newCapacity) {
                c7738m = this.fastBuffer;
                c7738m.f21184b = 0;
            } else {
                C7738m c7738m3 = new C7738m(new byte[newCapacity]);
                this.fastBuffer = c7738m3;
                c7738m = c7738m3;
            }
            C7724am.m26325a(file, c7738m.f21183a, i2);
            int m26383c = c7738m.m26383c();
            long m26384d = c7738m.m26384d();
            this.dataEnd = m26383c + 12;
            if (m26383c >= 0 && m26383c <= i2 - 12 && m26384d == c7738m.m26380b(12, m26383c) && parseData() == 0) {
                this.checksum = m26384d;
                return true;
            }
        }
        return false;
    }

    private boolean writeToABFile(C7738m c7738m) {
        int length = c7738m.f21183a.length;
        File file = new File(this.path, this.name + A_SUFFIX);
        File file2 = new File(this.path, this.name + B_SUFFIX);
        try {
            if (!C7724am.m26326a(file) || !C7724am.m26326a(file2)) {
                throw new Exception(OPEN_FILE_FAILED);
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j2 = length;
            randomAccessFile.setLength(j2);
            randomAccessFile2.setLength(j2);
            this.aChannel = randomAccessFile.getChannel();
            this.bChannel = randomAccessFile2.getChannel();
            MappedByteBuffer map = this.aChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j2);
            this.aBuffer = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            MappedByteBuffer map2 = this.bChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j2);
            this.bBuffer = map2;
            map2.order(ByteOrder.LITTLE_ENDIAN);
            this.aBuffer.put(c7738m.f21183a, 0, this.dataEnd);
            this.bBuffer.put(c7738m.f21183a, 0, this.dataEnd);
            return true;
        } catch (Exception e2) {
            error(e2);
            return false;
        }
    }

    private void checkValueSize(int i2, boolean z) {
        if (z) {
            if (i2 != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i2 < 0 || i2 >= 2048) {
            throw new IllegalStateException("value size out of bound");
        }
    }

    private void copyBuffer(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i2) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.bBuffer ? this.bChannel : this.aChannel).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bBuffer) {
                    this.bBuffer = map;
                } else {
                    this.aBuffer = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e2) {
                error(e2);
                toBlockingMode();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i2);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x017f, code lost:
    
        throw new java.lang.Exception(com.mbridge.msdk.foundation.tools.FastKV.PARSE_DATA_FAILED);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseData() {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.parseData():int");
    }

    public synchronized boolean contains(String str) {
        return this.data.containsKey(str);
    }

    public synchronized boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public synchronized boolean getBoolean(String str, boolean z) {
        C7728c.c cVar = (C7728c.c) this.data.get(str);
        if (cVar != null) {
            z = cVar.f21129b;
        }
        return z;
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public synchronized int getInt(String str, int i2) {
        C7728c.f fVar = (C7728c.f) this.data.get(str);
        if (fVar != null) {
            i2 = fVar.f21132b;
        }
        return i2;
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public synchronized float getFloat(String str, float f2) {
        C7728c.e eVar = (C7728c.e) this.data.get(str);
        if (eVar != null) {
            f2 = eVar.f21131b;
        }
        return f2;
    }

    public synchronized long getLong(String str) {
        C7728c.g gVar;
        gVar = (C7728c.g) this.data.get(str);
        return gVar == null ? 0L : gVar.f21133b;
    }

    public synchronized long getLong(String str, long j2) {
        C7728c.g gVar = (C7728c.g) this.data.get(str);
        if (gVar != null) {
            j2 = gVar.f21133b;
        }
        return j2;
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public synchronized double getDouble(String str, double d2) {
        C7728c.d dVar = (C7728c.d) this.data.get(str);
        if (dVar != null) {
            d2 = dVar.f21130b;
        }
        return d2;
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public synchronized String getString(String str, String str2) {
        C7728c.i iVar = (C7728c.i) this.data.get(str);
        if (iVar != null) {
            return iVar.f21137e ? getStringFromFile(iVar) : (String) iVar.f21134b;
        }
        return str2;
    }

    private String getStringFromFile(C7728c.i iVar) {
        try {
            byte[] m26329b = C7724am.m26329b(new File(this.path + this.name, (String) iVar.f21134b));
            if (m26329b != null && m26329b.length != 0) {
                return new String(m26329b, StandardCharsets.UTF_8);
            }
            return "";
        } catch (Exception e2) {
            error(e2);
        }
        return "";
    }

    public byte[] getArray(String str) {
        return getArray(str, EMPTY_ARRAY);
    }

    public synchronized byte[] getArray(String str, byte[] bArr) {
        C7728c.a aVar = (C7728c.a) this.data.get(str);
        if (aVar != null) {
            return aVar.f21137e ? getArrayFromFile(aVar) : (byte[]) aVar.f21134b;
        }
        return bArr;
    }

    private byte[] getArrayFromFile(C7728c.a aVar) {
        try {
            byte[] m26329b = C7724am.m26329b(new File(this.path + this.name, (String) aVar.f21134b));
            return m26329b != null ? m26329b : EMPTY_ARRAY;
        } catch (Exception e2) {
            error(e2);
            return EMPTY_ARRAY;
        }
    }

    public synchronized <T> T getObject(String str) {
        C7728c.h hVar = (C7728c.h) this.data.get(str);
        if (hVar != null) {
            return hVar.f21137e ? (T) getObjectFromFile(hVar) : (T) hVar.f21134b;
        }
        return null;
    }

    private Object getObjectFromFile(C7728c.h hVar) {
        try {
            byte[] m26329b = C7724am.m26329b(new File(this.path + this.name, (String) hVar.f21134b));
            if (m26329b != null) {
                int i2 = m26329b[0] & 255;
                String str = new String(m26329b, 1, i2, StandardCharsets.UTF_8);
                InterfaceC7708a interfaceC7708a = this.encoderMap.get(str);
                if (interfaceC7708a != null) {
                    int i3 = i2 + 1;
                    return interfaceC7708a.mo26183a(m26329b, i3, m26329b.length - i3);
                }
                warning(new Exception("No encoder for tag:".concat(str)));
                return null;
            }
            warning(new Exception("Read object data failed"));
            return null;
        } catch (Exception e2) {
            error(e2);
            return null;
        }
    }

    public synchronized Set<String> getStringSet(String str) {
        return (Set) getObject(str);
    }

    public synchronized void putBoolean(String str, boolean z) {
        checkKey(str);
        C7728c.c cVar = (C7728c.c) this.data.get(str);
        if (cVar == null) {
            wrapHeader(str, (byte) 1);
            int i2 = this.fastBuffer.f21184b;
            this.fastBuffer.m26372a((byte) (z ? 1 : 0));
            updateChange();
            this.data.put(str, new C7728c.c(i2, z));
            checkIfCommit();
        } else if (cVar.f21129b != z) {
            cVar.f21129b = z;
            updateBoolean((byte) (z ? 1 : 0), cVar.f21128a);
            checkIfCommit();
        }
    }

    public synchronized void putInt(String str, int i2) {
        checkKey(str);
        C7728c.f fVar = (C7728c.f) this.data.get(str);
        if (fVar == null) {
            wrapHeader(str, (byte) 2);
            int i3 = this.fastBuffer.f21184b;
            this.fastBuffer.m26373a(i2);
            updateChange();
            this.data.put(str, new C7728c.f(i3, i2));
            checkIfCommit();
        } else if (fVar.f21132b != i2) {
            fVar.f21132b = i2;
            updateInt32(i2, (fVar.f21132b ^ i2) & 4294967295L, fVar.f21128a);
            checkIfCommit();
        }
    }

    public synchronized void putFloat(String str, float f2) {
        checkKey(str);
        C7728c.e eVar = (C7728c.e) this.data.get(str);
        if (eVar == null) {
            wrapHeader(str, (byte) 3);
            int i2 = this.fastBuffer.f21184b;
            this.fastBuffer.m26373a(Float.floatToRawIntBits(f2));
            updateChange();
            this.data.put(str, new C7728c.e(i2, f2));
            checkIfCommit();
        } else if (eVar.f21131b != f2) {
            eVar.f21131b = f2;
            updateInt32(Float.floatToRawIntBits(f2), (Float.floatToRawIntBits(eVar.f21131b) ^ r6) & 4294967295L, eVar.f21128a);
            checkIfCommit();
        }
    }

    public synchronized void putLong(String str, long j2) {
        checkKey(str);
        C7728c.g gVar = (C7728c.g) this.data.get(str);
        if (gVar == null) {
            wrapHeader(str, (byte) 4);
            int i2 = this.fastBuffer.f21184b;
            this.fastBuffer.m26376a(j2);
            updateChange();
            this.data.put(str, new C7728c.g(i2, j2));
            checkIfCommit();
        } else if (gVar.f21133b != j2) {
            long j3 = j2 ^ gVar.f21133b;
            gVar.f21133b = j2;
            updateInt64(j2, j3, gVar.f21128a);
            checkIfCommit();
        }
    }

    public synchronized void putDouble(String str, double d2) {
        checkKey(str);
        C7728c.d dVar = (C7728c.d) this.data.get(str);
        if (dVar == null) {
            wrapHeader(str, (byte) 5);
            int i2 = this.fastBuffer.f21184b;
            this.fastBuffer.m26376a(Double.doubleToRawLongBits(d2));
            updateChange();
            this.data.put(str, new C7728c.d(i2, d2));
            checkIfCommit();
        } else if (dVar.f21130b != d2) {
            long doubleToRawLongBits = Double.doubleToRawLongBits(d2);
            long doubleToRawLongBits2 = Double.doubleToRawLongBits(dVar.f21130b) ^ doubleToRawLongBits;
            dVar.f21130b = d2;
            updateInt64(doubleToRawLongBits, doubleToRawLongBits2, dVar.f21128a);
            checkIfCommit();
        }
    }

    public synchronized void putString(String str, String str2) {
        checkKey(str);
        if (str2 == null) {
            remove(str);
        } else {
            C7728c.i iVar = (C7728c.i) this.data.get(str);
            if (str2.length() * 3 < 2048) {
                fastPutString(str, str2, iVar);
            } else {
                addOrUpdate(str, str2, str2.isEmpty() ? EMPTY_ARRAY : str2.getBytes(StandardCharsets.UTF_8), iVar, (byte) 6);
            }
        }
    }

    public synchronized void putArray(String str, byte[] bArr) {
        checkKey(str);
        if (bArr == null) {
            remove(str);
        } else {
            addOrUpdate(str, bArr, bArr, (C7728c.a) this.data.get(str), (byte) 7);
        }
    }

    public synchronized <T> void putObject(String str, T t, InterfaceC7708a<T> interfaceC7708a) {
        byte[] bArr;
        checkKey(str);
        if (interfaceC7708a == null) {
            throw new IllegalArgumentException("Encoder is null");
        }
        String mo26184a = interfaceC7708a.mo26184a();
        if (mo26184a == null || mo26184a.isEmpty() || mo26184a.length() > 50) {
            throw new IllegalArgumentException("Invalid encoder tag:" + mo26184a);
        }
        if (!this.encoderMap.containsKey(mo26184a)) {
            throw new IllegalArgumentException("Encoder hasn't been registered");
        }
        if (t == null) {
            remove(str);
            return;
        }
        try {
            bArr = interfaceC7708a.mo26185a(t);
        } catch (Exception e2) {
            error(e2);
            bArr = null;
        }
        if (bArr == null) {
            remove(str);
            return;
        }
        int m26369b = C7738m.m26369b(mo26184a);
        C7738m c7738m = new C7738m(m26369b + 1 + bArr.length);
        c7738m.m26372a((byte) m26369b);
        c7738m.m26377a(mo26184a);
        c7738m.m26379a(bArr);
        addOrUpdate(str, t, c7738m.f21183a, (C7728c.h) this.data.get(str), (byte) 8);
    }

    public synchronized void putStringSet(String str, Set<String> set) {
        if (set == null) {
            remove(str);
        } else {
            putObject(str, set, C7721aj.f21116a);
        }
    }

    public synchronized void remove(String str) {
        C7728c.b bVar = this.data.get(str);
        if (bVar != null) {
            this.data.remove(str);
            byte mo26344a = bVar.mo26344a();
            String str2 = null;
            if (mo26344a <= 5) {
                remove(mo26344a, bVar.f21128a - (C7738m.m26369b(str) + 2), bVar.f21128a + TYPE_SIZE[mo26344a]);
            } else {
                C7728c.j jVar = (C7728c.j) bVar;
                remove(mo26344a, jVar.f21135c, jVar.f21128a + jVar.f21136d);
                if (jVar.f21137e) {
                    str2 = (String) jVar.f21134b;
                }
            }
            byte b2 = (byte) (mo26344a | Byte.MIN_VALUE);
            if (this.writingMode == 0) {
                this.aBuffer.putLong(4, this.checksum);
                this.aBuffer.put(this.removeStart, b2);
                this.bBuffer.putLong(4, this.checksum);
                this.bBuffer.put(this.removeStart, b2);
            } else {
                this.fastBuffer.m26375a(4, this.checksum);
            }
            this.removeStart = 0;
            if (str2 != null) {
                C7724am.m26330c(new File(this.path + this.name, str2));
            }
            checkGC();
            checkIfCommit();
        }
    }

    public synchronized void clear() {
        resetData();
        if (this.writingMode != 0) {
            deleteCFiles();
        }
    }

    public synchronized Map<String, Object> getAll() {
        Object valueOf;
        int size = this.data.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, C7728c.b> entry : this.data.entrySet()) {
            String key = entry.getKey();
            C7728c.b value = entry.getValue();
            switch (value.mo26344a()) {
                case 1:
                    valueOf = Boolean.valueOf(((C7728c.c) value).f21129b);
                    break;
                case 2:
                    valueOf = Integer.valueOf(((C7728c.f) value).f21132b);
                    break;
                case 3:
                    valueOf = Float.valueOf(((C7728c.e) value).f21131b);
                    break;
                case 4:
                    valueOf = Long.valueOf(((C7728c.g) value).f21133b);
                    break;
                case 5:
                    valueOf = Double.valueOf(((C7728c.d) value).f21130b);
                    break;
                case 6:
                    C7728c.i iVar = (C7728c.i) value;
                    if (iVar.f21137e) {
                        valueOf = getStringFromFile(iVar);
                        break;
                    } else {
                        valueOf = iVar.f21134b;
                        break;
                    }
                case 7:
                    C7728c.a aVar = (C7728c.a) value;
                    if (aVar.f21137e) {
                        valueOf = getArrayFromFile(aVar);
                        break;
                    } else {
                        valueOf = aVar.f21134b;
                        break;
                    }
                case 8:
                    C7728c.h hVar = (C7728c.h) value;
                    if (hVar.f21137e) {
                        valueOf = getObjectFromFile(hVar);
                        break;
                    } else {
                        valueOf = ((C7728c.h) value).f21134b;
                        break;
                    }
                default:
                    valueOf = null;
                    break;
            }
            hashMap.put(key, valueOf);
        }
        return hashMap;
    }

    public void putAll(Map<String, Object> map) {
        putAll(map, null);
    }

    public synchronized void putAll(Map<String, Object> map, Map<Class, InterfaceC7708a> map2) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && !key.isEmpty()) {
                if (value instanceof String) {
                    putString(key, (String) value);
                } else if (value instanceof Boolean) {
                    putBoolean(key, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    putInt(key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    putLong(key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    putFloat(key, ((Float) value).floatValue());
                } else if (value instanceof Double) {
                    putDouble(key, ((Double) value).doubleValue());
                } else if (value instanceof Set) {
                    Set set = (Set) value;
                    if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                        putStringSet(key, (Set) value);
                    }
                } else if (value instanceof byte[]) {
                    putArray(key, (byte[]) value);
                } else if (map2 != null) {
                    InterfaceC7708a interfaceC7708a = map2.get(value.getClass());
                    if (interfaceC7708a != null) {
                        putObject(key, value, interfaceC7708a);
                    } else {
                        warning(new Exception("missing encoder for type:" + value.getClass()));
                    }
                } else {
                    warning(new Exception("missing encoders"));
                }
            }
        }
    }

    public synchronized void force() {
        if (this.writingMode == 0) {
            this.aBuffer.force();
            this.bBuffer.force();
        }
    }

    public synchronized void disableAutoCommit() {
        this.autoCommit = false;
    }

    public synchronized boolean commit() {
        this.autoCommit = true;
        return commitToCFile();
    }

    private void checkIfCommit() {
        if (this.writingMode == 0 || !this.autoCommit) {
            return;
        }
        commitToCFile();
    }

    private boolean commitToCFile() {
        int i2 = this.writingMode;
        if (i2 == 1) {
            this.executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.FastKV.1
                @Override // java.lang.Runnable
                public final void run() {
                    FastKV.this.writeToCFile();
                }
            });
        } else if (i2 == 2) {
            return writeToCFile();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean writeToCFile() {
        try {
            File file = new File(this.path, this.name + TEMP_SUFFIX);
            if (C7724am.m26326a(file)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.setLength(this.dataEnd);
                randomAccessFile.write(this.fastBuffer.f21183a, 0, this.dataEnd);
                randomAccessFile.close();
                File file2 = new File(this.path, this.name + C_SUFFIX);
                if (!file2.exists() || file2.delete()) {
                    if (file.renameTo(file2)) {
                        return true;
                    }
                    warning(new Exception("rename failed"));
                }
            }
        } catch (Exception e2) {
            error(e2);
        }
        return false;
    }

    private void deleteCFiles() {
        try {
            C7724am.m26330c(new File(this.path, this.name + C_SUFFIX));
            C7724am.m26330c(new File(this.path, this.name + TEMP_SUFFIX));
        } catch (Exception e2) {
            error(e2);
        }
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        C7724am.m26324a(this.aChannel);
        C7724am.m26324a(this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void resetData() {
        if (this.writingMode == 0) {
            try {
                resetBuffer(this.aBuffer);
                resetBuffer(this.bBuffer);
            } catch (IOException unused) {
                toBlockingMode();
            }
        }
        clearData();
        C7724am.m26330c(new File(this.path + this.name));
    }

    private void resetBuffer(MappedByteBuffer mappedByteBuffer) throws IOException {
        int capacity = mappedByteBuffer.capacity();
        int i2 = PAGE_SIZE;
        if (capacity != i2) {
            FileChannel fileChannel = mappedByteBuffer == this.aBuffer ? this.aChannel : this.bChannel;
            fileChannel.truncate(i2);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i2);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.aBuffer) {
                this.aBuffer = map;
            } else {
                this.bBuffer = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0L;
        clearInvalid();
        this.data.clear();
        C7738m c7738m = this.fastBuffer;
        if (c7738m == null || c7738m.f21183a.length != PAGE_SIZE) {
            this.fastBuffer = new C7738m(PAGE_SIZE);
        } else {
            this.fastBuffer.m26374a(0, 0);
            this.fastBuffer.m26375a(4, 0L);
        }
    }

    private void checkKey(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    private void checkKeySize(int i2) {
        if (i2 > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    private void wrapHeader(String str, byte b2) {
        wrapHeader(str, b2, TYPE_SIZE[b2]);
    }

    private void wrapHeader(String str, byte b2, int i2) {
        int m26369b = C7738m.m26369b(str);
        checkKeySize(m26369b);
        this.updateSize = m26369b + 2 + i2;
        preparePutBytes();
        this.fastBuffer.m26372a(b2);
        putKey(str, m26369b);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.m26380b(this.updateStart, this.updateSize);
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            syncABBuffer(this.aBuffer);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            syncABBuffer(this.bBuffer);
        } else {
            if (this.sizeChanged) {
                this.fastBuffer.m26374a(0, this.dataEnd - 12);
            }
            this.fastBuffer.m26375a(4, this.checksum);
        }
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
    }

    private void syncABBuffer(MappedByteBuffer mappedByteBuffer) {
        if (this.sizeChanged && mappedByteBuffer != this.aBuffer) {
            mappedByteBuffer.putInt(0, this.dataEnd - 12);
        }
        mappedByteBuffer.putLong(4, this.checksum);
        int i2 = this.removeStart;
        if (i2 != 0) {
            mappedByteBuffer.put(i2, this.fastBuffer.f21183a[this.removeStart]);
        }
        if (this.updateSize != 0) {
            mappedByteBuffer.position(this.updateStart);
            mappedByteBuffer.put(this.fastBuffer.f21183a, this.updateStart, this.updateSize);
        }
    }

    private int bytesThreshold() {
        int i2 = this.dataEnd;
        if (i2 <= 16384) {
            return 4096;
        }
        return i2 <= 65536 ? 8192 : 16384;
    }

    private void ensureSize(int i2) {
        int length = this.fastBuffer.f21183a.length;
        int i3 = this.dataEnd + i2;
        if (i3 >= length) {
            int i4 = this.invalidBytes;
            if (i4 > i2 && i4 > bytesThreshold()) {
                m26182gc(i2);
                return;
            }
            int newCapacity = getNewCapacity(length, i3);
            byte[] bArr = new byte[newCapacity];
            System.arraycopy(this.fastBuffer.f21183a, 0, bArr, 0, this.dataEnd);
            this.fastBuffer.f21183a = bArr;
            if (this.writingMode == 0) {
                try {
                    long j2 = newCapacity;
                    MappedByteBuffer map = this.aChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j2);
                    this.aBuffer = map;
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    MappedByteBuffer map2 = this.bChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j2);
                    this.bBuffer = map2;
                    map2.order(ByteOrder.LITTLE_ENDIAN);
                } catch (IOException e2) {
                    error(new Exception(MAP_FAILED, e2));
                    this.fastBuffer.m26374a(0, this.dataEnd - 12);
                    this.fastBuffer.m26375a(4, this.checksum);
                    toBlockingMode();
                }
            }
        }
    }

    private void updateBoolean(byte b2, int i2) {
        long shiftCheckSum = this.checksum ^ shiftCheckSum(1L, i2);
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.put(i2, b2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.put(i2, b2);
        } else {
            this.fastBuffer.m26375a(4, shiftCheckSum);
        }
        this.fastBuffer.f21183a[i2] = b2;
    }

    private void updateInt32(int i2, long j2, int i3) {
        long shiftCheckSum = shiftCheckSum(j2, i3) ^ this.checksum;
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.putInt(i3, i2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putInt(i3, i2);
        } else {
            this.fastBuffer.m26375a(4, shiftCheckSum);
        }
        this.fastBuffer.m26374a(i3, i2);
    }

    private void updateInt64(long j2, long j3, int i2) {
        long shiftCheckSum = shiftCheckSum(j3, i2) ^ this.checksum;
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.putLong(i2, j2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putLong(i2, j2);
        } else {
            this.fastBuffer.m26375a(4, shiftCheckSum);
        }
        this.fastBuffer.m26375a(i2, j2);
    }

    private void updateBytes(int i2, byte[] bArr) {
        int length = bArr.length;
        this.checksum ^= this.fastBuffer.m26380b(i2, length);
        this.fastBuffer.f21184b = i2;
        this.fastBuffer.m26379a(bArr);
        long m26380b = this.checksum ^ this.fastBuffer.m26380b(i2, length);
        this.checksum = m26380b;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i2);
            this.aBuffer.put(bArr);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i2);
            this.bBuffer.put(bArr);
            return;
        }
        this.fastBuffer.m26375a(4, m26380b);
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int i2 = this.dataEnd;
        this.updateStart = i2;
        this.dataEnd = this.updateSize + i2;
        this.fastBuffer.f21184b = i2;
        this.sizeChanged = true;
    }

    private void putKey(String str, int i2) {
        this.fastBuffer.m26372a((byte) i2);
        if (i2 == str.length()) {
            str.getBytes(0, i2, this.fastBuffer.f21183a, this.fastBuffer.f21184b);
            this.fastBuffer.f21184b += i2;
            return;
        }
        this.fastBuffer.m26377a(str);
    }

    private void putStringValue(String str, int i2) {
        this.fastBuffer.m26378a((short) i2);
        if (i2 == str.length()) {
            str.getBytes(0, i2, this.fastBuffer.f21183a, this.fastBuffer.f21184b);
        } else {
            this.fastBuffer.m26377a(str);
        }
    }

    private void fastPutString(String str, String str2, C7728c.i iVar) {
        int m26369b = C7738m.m26369b(str2);
        if (iVar == null) {
            int m26369b2 = C7738m.m26369b(str);
            checkKeySize(m26369b2);
            int i2 = m26369b2 + 4;
            this.updateSize = i2 + m26369b;
            preparePutBytes();
            this.fastBuffer.m26372a((byte) 6);
            putKey(str, m26369b2);
            putStringValue(str2, m26369b);
            Map<String, C7728c.b> map = this.data;
            int i3 = this.updateStart;
            map.put(str, new C7728c.i(i3, i3 + i2, str2, m26369b, false));
            updateChange();
        } else {
            int i4 = iVar.f21128a - iVar.f21135c;
            boolean z = false;
            if (iVar.f21136d == m26369b) {
                this.checksum ^= this.fastBuffer.m26380b(iVar.f21128a, iVar.f21136d);
                if (m26369b == str2.length()) {
                    str2.getBytes(0, m26369b, this.fastBuffer.f21183a, iVar.f21128a);
                } else {
                    this.fastBuffer.f21184b = iVar.f21128a;
                    this.fastBuffer.m26377a(str2);
                }
                this.updateStart = iVar.f21128a;
                this.updateSize = m26369b;
            } else {
                this.updateSize = i4 + m26369b;
                preparePutBytes();
                this.fastBuffer.m26372a((byte) 6);
                int i5 = i4 - 3;
                System.arraycopy(this.fastBuffer.f21183a, iVar.f21135c + 1, this.fastBuffer.f21183a, this.fastBuffer.f21184b, i5);
                this.fastBuffer.f21184b += i5;
                putStringValue(str2, m26369b);
                remove((byte) 6, iVar.f21135c, iVar.f21128a + iVar.f21136d);
                r3 = iVar.f21137e ? (String) iVar.f21134b : null;
                iVar.f21137e = false;
                iVar.f21135c = this.updateStart;
                iVar.f21128a = this.updateStart + i4;
                iVar.f21136d = m26369b;
                z = true;
            }
            iVar.f21134b = str2;
            updateChange();
            if (z) {
                checkGC();
            }
            if (r3 != null) {
                C7724am.m26330c(new File(this.path + this.name, r3));
            }
        }
        checkIfCommit();
    }

    private void addOrUpdate(String str, Object obj, byte[] bArr, C7728c.j jVar, byte b2) {
        if (jVar == null) {
            addObject(str, obj, bArr, b2);
        } else if (jVar.f21137e || jVar.f21136d != bArr.length) {
            updateObject(str, obj, bArr, jVar);
        } else {
            updateBytes(jVar.f21128a, bArr);
            jVar.f21134b = obj;
        }
        checkIfCommit();
    }

    private void addObject(String str, Object obj, byte[] bArr, byte b2) {
        Object obj2;
        int length;
        C7728c.b hVar;
        int saveArray = saveArray(str, bArr, b2);
        if (saveArray != 0) {
            String str2 = this.tempExternalName;
            boolean z = str2 != null;
            if (z) {
                this.tempExternalName = null;
                obj2 = str2;
                length = 32;
            } else {
                obj2 = obj;
                length = bArr.length;
            }
            if (b2 == 6) {
                hVar = new C7728c.i(this.updateStart, saveArray, (String) obj2, length, z);
            } else if (b2 == 7) {
                hVar = new C7728c.a(this.updateStart, saveArray, obj2, length, z);
            } else {
                hVar = new C7728c.h(this.updateStart, saveArray, obj2, length, z);
            }
            this.data.put(str, hVar);
            updateChange();
        }
    }

    private void updateObject(String str, Object obj, byte[] bArr, C7728c.j jVar) {
        int saveArray = saveArray(str, bArr, jVar.mo26344a());
        if (saveArray != 0) {
            String str2 = jVar.f21137e ? (String) jVar.f21134b : null;
            remove(jVar.mo26344a(), jVar.f21135c, jVar.f21128a + jVar.f21136d);
            boolean z = this.tempExternalName != null;
            jVar.f21135c = this.updateStart;
            jVar.f21128a = saveArray;
            jVar.f21137e = z;
            if (z) {
                jVar.f21134b = this.tempExternalName;
                jVar.f21136d = 32;
                this.tempExternalName = null;
            } else {
                jVar.f21134b = obj;
                jVar.f21136d = bArr.length;
            }
            updateChange();
            checkGC();
            if (str2 != null) {
                C7724am.m26330c(new File(this.path + this.name, str2));
            }
        }
    }

    private int saveArray(String str, byte[] bArr, byte b2) {
        this.tempExternalName = null;
        if (bArr.length < 2048) {
            return wrapArray(str, bArr, b2);
        }
        info("large value, key: " + str + ", size: " + bArr.length);
        String m26323a = C7724am.m26323a();
        if (C7724am.m26327a(new File(this.path + this.name, m26323a), bArr)) {
            this.tempExternalName = m26323a;
            byte[] bArr2 = new byte[32];
            m26323a.getBytes(0, 32, bArr2, 0);
            return wrapArray(str, bArr2, (byte) (b2 | 64));
        }
        error("save large value failed");
        return 0;
    }

    private int wrapArray(String str, byte[] bArr, byte b2) {
        wrapHeader(str, b2, bArr.length + 2);
        this.fastBuffer.m26378a((short) bArr.length);
        int i2 = this.fastBuffer.f21184b;
        this.fastBuffer.m26379a(bArr);
        return i2;
    }

    private void remove(byte b2, int i2, int i3) {
        countInvalid(i2, i3);
        this.checksum ^= ((this.fastBuffer.f21183a[i2] ^ r8) & 255) << ((i2 & 7) << 3);
        this.fastBuffer.f21183a[i2] = (byte) (b2 | Byte.MIN_VALUE);
        this.removeStart = i2;
    }

    private void checkGC() {
        if (this.invalidBytes < (bytesThreshold() << 1)) {
            if (this.invalids.size() < (this.dataEnd < 16384 ? 80 : Opcodes.IF_ICMPNE)) {
                return;
            }
        }
        m26182gc(0);
    }

    private void mergeInvalids() {
        int size = this.invalids.size() - 1;
        C7710c c7710c = this.invalids.get(size);
        while (size > 0) {
            size--;
            C7710c c7710c2 = this.invalids.get(size);
            if (c7710c.f21056a == c7710c2.f21057b) {
                c7710c2.f21057b = c7710c.f21057b;
                this.invalids.remove(size + 1);
            }
            c7710c = c7710c2;
        }
    }

    /* renamed from: gc */
    void m26182gc(int i2) {
        Collections.sort(this.invalids);
        mergeInvalids();
        C7710c c7710c = this.invalids.get(0);
        int i3 = c7710c.f21056a;
        int i4 = this.dataEnd;
        int i5 = i4 - this.invalidBytes;
        int i6 = i5 - 12;
        int i7 = i5 - i3;
        int i8 = i4 - i3;
        boolean z = i6 < i8 + i7;
        if (!z) {
            this.checksum ^= this.fastBuffer.m26380b(i3, i8);
        }
        int size = this.invalids.size();
        int i9 = size - 1;
        int i10 = this.dataEnd - this.invalids.get(i9).f21057b;
        int[] iArr = new int[(i10 > 0 ? size : i9) << 1];
        int i11 = c7710c.f21056a;
        int i12 = c7710c.f21057b;
        int i13 = 1;
        while (i13 < size) {
            C7710c c7710c2 = this.invalids.get(i13);
            int i14 = c7710c2.f21056a - i12;
            int i15 = size;
            System.arraycopy(this.fastBuffer.f21183a, i12, this.fastBuffer.f21183a, i11, i14);
            int i16 = (i13 - 1) << 1;
            iArr[i16] = i12;
            iArr[i16 + 1] = i12 - i11;
            i11 += i14;
            i12 = c7710c2.f21057b;
            i13++;
            size = i15;
        }
        if (i10 > 0) {
            System.arraycopy(this.fastBuffer.f21183a, i12, this.fastBuffer.f21183a, i11, i10);
            int i17 = i9 << 1;
            iArr[i17] = i12;
            iArr[i17 + 1] = i12 - i11;
        }
        clearInvalid();
        if (z) {
            this.checksum = this.fastBuffer.m26380b(12, i6);
        } else {
            this.checksum ^= this.fastBuffer.m26380b(i3, i7);
        }
        this.dataEnd = i5;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i3);
            this.aBuffer.put(this.fastBuffer.f21183a, i3, i7);
            this.aBuffer.putInt(0, i6);
            this.bBuffer.putInt(0, i6);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i3);
            this.bBuffer.put(this.fastBuffer.f21183a, i3, i7);
        } else {
            this.fastBuffer.m26374a(0, i6);
            this.fastBuffer.m26375a(4, this.checksum);
        }
        updateOffset(i3, iArr);
        int i18 = i5 + i2;
        if (this.fastBuffer.f21183a.length - i18 > TRUNCATE_THRESHOLD) {
            truncate(i18);
        }
        info(GC_FINISH);
    }

    private void updateOffset(int i2, int[] iArr) {
        for (C7728c.b bVar : this.data.values()) {
            if (bVar.f21128a > i2) {
                int i3 = bVar.f21128a;
                int length = (iArr.length >> 1) - 1;
                int i4 = 0;
                while (true) {
                    if (i4 > length) {
                        break;
                    }
                    int i5 = (i4 + length) >>> 1;
                    int i6 = iArr[i5 << 1];
                    if (i6 >= i3) {
                        if (i6 <= i3) {
                            length = i5;
                            break;
                        }
                        length = i5 - 1;
                    } else {
                        i4 = i5 + 1;
                    }
                }
                int i7 = iArr[(length << 1) + 1];
                bVar.f21128a -= i7;
                if (bVar.mo26344a() >= 6) {
                    ((C7728c.j) bVar).f21135c -= i7;
                }
            }
        }
    }

    private void truncate(int i2) {
        int i3 = PAGE_SIZE;
        int newCapacity = getNewCapacity(i3, i2 + i3);
        if (newCapacity >= this.fastBuffer.f21183a.length) {
            return;
        }
        byte[] bArr = new byte[newCapacity];
        System.arraycopy(this.fastBuffer.f21183a, 0, bArr, 0, this.dataEnd);
        this.fastBuffer.f21183a = bArr;
        if (this.writingMode == 0) {
            try {
                long j2 = newCapacity;
                this.aChannel.truncate(j2);
                MappedByteBuffer map = this.aChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j2);
                this.aBuffer = map;
                map.order(ByteOrder.LITTLE_ENDIAN);
                this.bChannel.truncate(j2);
                MappedByteBuffer map2 = this.bChannel.map(FileChannel.MapMode.READ_WRITE, 0L, j2);
                this.bBuffer = map2;
                map2.order(ByteOrder.LITTLE_ENDIAN);
            } catch (IOException e2) {
                error(new Exception(MAP_FAILED, e2));
                toBlockingMode();
            }
        }
        info(TRUNCATE_FINISH);
    }

    private int getNewCapacity(int i2, int i3) {
        if (i3 > DATA_SIZE_LIMIT) {
            throw new IllegalStateException("data size out of limit");
        }
        int i4 = PAGE_SIZE;
        if (i3 <= i4) {
            return i4;
        }
        while (i2 < i3) {
            int i5 = DOUBLE_LIMIT;
            i2 = i2 <= i5 ? i2 << 1 : i2 + i5;
        }
        return i2;
    }

    private void countInvalid(int i2, int i3) {
        this.invalidBytes += i3 - i2;
        this.invalids.add(new C7710c(i2, i3));
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    /* renamed from: com.mbridge.msdk.foundation.tools.FastKV$c */
    private static class C7710c implements Comparable<C7710c> {

        /* renamed from: a */
        int f21056a;

        /* renamed from: b */
        int f21057b;

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(C7710c c7710c) {
            return this.f21056a - c7710c.f21056a;
        }

        C7710c(int i2, int i3) {
            this.f21056a = i2;
            this.f21057b = i3;
        }
    }

    private void error(String str) {
        InterfaceC7709b interfaceC7709b = this.logger;
        if (interfaceC7709b != null) {
            interfaceC7709b.mo26188b(this.name, new Exception(str));
        }
    }

    private void error(Exception exc) {
        InterfaceC7709b interfaceC7709b = this.logger;
        if (interfaceC7709b != null) {
            interfaceC7709b.mo26188b(this.name, exc);
        }
    }

    private void warning(Exception exc) {
        InterfaceC7709b interfaceC7709b = this.logger;
        if (interfaceC7709b != null) {
            interfaceC7709b.mo26186a(this.name, exc);
        }
    }

    private void info(String str) {
        InterfaceC7709b interfaceC7709b = this.logger;
        if (interfaceC7709b != null) {
            interfaceC7709b.mo26187a(this.name, str);
        }
    }

    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = new ConcurrentHashMap();
        private InterfaceC7708a[] encoders;
        private final String name;
        private final String path;
        private int writingMode = 0;

        public Builder(String str, String str2) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("path is empty");
            }
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            if (!str.endsWith("/")) {
                str = str + '/';
            }
            this.path = str;
            this.name = str2;
        }

        public Builder encoder(InterfaceC7708a[] interfaceC7708aArr) {
            this.encoders = interfaceC7708aArr;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public FastKV build() {
            String str = this.path + this.name;
            Map<String, FastKV> map = INSTANCE_MAP;
            FastKV fastKV = map.get(str);
            if (fastKV == null) {
                synchronized (Builder.class) {
                    fastKV = map.get(str);
                    if (fastKV == null) {
                        fastKV = new FastKV(this.path, this.name, this.encoders, this.writingMode);
                        map.put(str, fastKV);
                    }
                }
            }
            return fastKV;
        }
    }

    public synchronized String toString() {
        return "FastKV: path:" + this.path + " name:" + this.name;
    }
}
