package org.objectweb.asm.commons;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ByteVector;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;

/* loaded from: classes4.dex */
public final class ModuleHashesAttribute extends Attribute {
    public String algorithm;
    public List<byte[]> hashes;
    public List<String> modules;

    public ModuleHashesAttribute(String str, List<String> list, List<byte[]> list2) {
        super("ModuleHashes");
        this.algorithm = str;
        this.modules = list;
        this.hashes = list2;
    }

    public ModuleHashesAttribute() {
        this(null, null, null);
    }

    @Override // org.objectweb.asm.Attribute
    protected Attribute read(ClassReader classReader, int i2, int i3, char[] cArr, int i4, Label[] labelArr) {
        String readUTF8 = classReader.readUTF8(i2, cArr);
        int i5 = i2 + 2;
        int readUnsignedShort = classReader.readUnsignedShort(i5);
        int i6 = i5 + 2;
        ArrayList arrayList = new ArrayList(readUnsignedShort);
        ArrayList arrayList2 = new ArrayList(readUnsignedShort);
        for (int i7 = 0; i7 < readUnsignedShort; i7++) {
            String readModule = classReader.readModule(i6, cArr);
            int i8 = i6 + 2;
            arrayList.add(readModule);
            int readUnsignedShort2 = classReader.readUnsignedShort(i8);
            i6 = i8 + 2;
            byte[] bArr = new byte[readUnsignedShort2];
            for (int i9 = 0; i9 < readUnsignedShort2; i9++) {
                bArr[i9] = (byte) classReader.readByte(i6);
                i6++;
            }
            arrayList2.add(bArr);
        }
        return new ModuleHashesAttribute(readUTF8, arrayList, arrayList2);
    }

    @Override // org.objectweb.asm.Attribute
    protected ByteVector write(ClassWriter classWriter, byte[] bArr, int i2, int i3, int i4) {
        ByteVector byteVector = new ByteVector();
        byteVector.putShort(classWriter.newUTF8(this.algorithm));
        List<String> list = this.modules;
        if (list == null) {
            byteVector.putShort(0);
        } else {
            int size = list.size();
            byteVector.putShort(size);
            for (int i5 = 0; i5 < size; i5++) {
                String str = this.modules.get(i5);
                byte[] bArr2 = this.hashes.get(i5);
                byteVector.putShort(classWriter.newModule(str)).putShort(bArr2.length).putByteArray(bArr2, 0, bArr2.length);
            }
        }
        return byteVector;
    }
}
