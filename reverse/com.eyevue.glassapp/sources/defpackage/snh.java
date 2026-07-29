package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public class snh implements ada.a {
    public final String a;
    public final String b;

    public snh(String str, String str2) {
        this.a = e80.toUpperCase(str);
        this.b = str2;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        snh snhVar = (snh) obj;
        return this.a.equals(snhVar.a) && this.b.equals(snhVar.b);
    }

    public int hashCode() {
        return ((527 + this.a.hashCode()) * 31) + this.b.hashCode();
    }

    @Override // ada.a
    public void populateMediaMetadata(q1a.b bVar) {
        String str = this.a;
        str.hashCode();
        switch (str) {
            case "TOTALTRACKS":
                Integer numTryParse = y08.tryParse(this.b);
                if (numTryParse != null) {
                    bVar.setTotalTrackCount(numTryParse);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numTryParse2 = y08.tryParse(this.b);
                if (numTryParse2 != null) {
                    bVar.setTotalDiscCount(numTryParse2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numTryParse3 = y08.tryParse(this.b);
                if (numTryParse3 != null) {
                    bVar.setTrackNumber(numTryParse3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.setAlbumTitle(this.b);
                break;
            case "GENRE":
                bVar.setGenre(this.b);
                break;
            case "TITLE":
                bVar.setTitle(this.b);
                break;
            case "DESCRIPTION":
                bVar.setDescription(this.b);
                break;
            case "DISCNUMBER":
                Integer numTryParse4 = y08.tryParse(this.b);
                if (numTryParse4 != null) {
                    bVar.setDiscNumber(numTryParse4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.setAlbumArtist(this.b);
                break;
            case "ARTIST":
                bVar.setArtist(this.b);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
