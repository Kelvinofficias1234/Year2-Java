public class QuranVerse extends Note {
    private String surahName;
    private String verseNumber;
    private String verseText;

    public QuranVerse(int id, String surahName, String verseNumber, String verseText, String reflection) {
        super(id, reflection);
        this.surahName = surahName;
        this.verseNumber = verseNumber;
        this.verseText = verseText;
    }

    public String getSurahName() {
        return surahName;
    }

    public void setSurahName(String surahName) {
        this.surahName = surahName;
    }

    public String getVerseNumber() {
        return verseNumber;
    }

    public void setVerseNumber(String verseNumber) {
        this.verseNumber = verseNumber;
    }

    public String getVerseText() {
        return verseText;
    }

    public void setVerseText(String verseText) {
        this.verseText = verseText;
    }

    @Override
    public String displayDetails() {
        String refl = (getReflection() == null || getReflection().isBlank()) ? "None" : getReflection();
        return "[" + getId() + "] " + surahName + " (" + verseNumber + ") - \"" + verseText
                + "\" | Personal reflection: " + refl;
    }
}
