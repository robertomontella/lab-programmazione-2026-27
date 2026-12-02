from reportlab.lib import colors
from reportlab.lib.enums import TA_CENTER
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import mm
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, PageBreak, Preformatted, KeepTogether
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont
from reportlab.lib.colors import HexColor
from reportlab.pdfgen.canvas import Canvas
import os

OUT = "output/pdf/appunti_esercizi_lezione_8.pdf"
os.makedirs(os.path.dirname(OUT), exist_ok=True)
try:
    pdfmetrics.registerFont(TTFont("DejaVu", "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"))
    pdfmetrics.registerFont(TTFont("DejaVuMono", "/usr/share/fonts/truetype/dejavu/DejaVuSansMono.ttf"))
    FONT, MONO = "DejaVu", "DejaVuMono"
except Exception:
    FONT, MONO = "Helvetica", "Courier"

navy = HexColor("#17324D")
blue = HexColor("#2F6F9F")
light = HexColor("#EEF5FA")
gold = HexColor("#F4B942")
ink = HexColor("#24313A")
muted = HexColor("#63727D")

styles = getSampleStyleSheet()
styles.add(ParagraphStyle(name="TitleIT", parent=styles["Title"], fontName=FONT, fontSize=24, leading=29, textColor=navy, alignment=TA_CENTER, spaceAfter=8))
styles.add(ParagraphStyle(name="Sub", parent=styles["Normal"], fontName=FONT, fontSize=10.5, leading=15, textColor=muted, alignment=TA_CENTER, spaceAfter=16))
styles.add(ParagraphStyle(name="H1IT", parent=styles["Heading1"], fontName=FONT, fontSize=16, leading=20, textColor=navy, spaceBefore=10, spaceAfter=7))
styles.add(ParagraphStyle(name="H2IT", parent=styles["Heading2"], fontName=FONT, fontSize=11.5, leading=15, textColor=blue, spaceBefore=7, spaceAfter=4))
styles.add(ParagraphStyle(name="BodyIT", parent=styles["BodyText"], fontName=FONT, fontSize=9.2, leading=13, textColor=ink, spaceAfter=5))
styles.add(ParagraphStyle(name="SmallIT", parent=styles["BodyText"], fontName=FONT, fontSize=8, leading=11, textColor=muted, spaceAfter=3))
styles.add(ParagraphStyle(name="Box", parent=styles["BodyText"], fontName=FONT, fontSize=9, leading=13, textColor=ink, leftIndent=7, rightIndent=7, spaceBefore=4, spaceAfter=4))

def P(text, style="BodyIT"):
    return Paragraph(text, styles[style])

def code(text):
    return Preformatted(text.strip("\n"), ParagraphStyle("Code", fontName=MONO, fontSize=7.5, leading=10, textColor=HexColor("#1E2933"), backColor=HexColor("#EEF5FA"), borderColor=HexColor("#B8CBD8"), borderWidth=0.6, borderPadding=6, spaceBefore=4, spaceAfter=7))

def box(title, text, color=light):
    t = Table([[P(f"<b>{title}</b><br/>{text}", "Box")]], colWidths=[174*mm])
    t.setStyle(TableStyle([("BACKGROUND", (0,0), (-1,-1), color), ("BOX", (0,0), (-1,-1), 0.6, blue), ("LEFTPADDING", (0,0), (-1,-1), 2), ("RIGHTPADDING", (0,0), (-1,-1), 2)]))
    return t

def bullets(items):
    return [P("&#8226; " + x) for x in items]

def footer(canvas: Canvas, doc):
    canvas.saveState()
    canvas.setStrokeColor(HexColor("#D8E0E5")); canvas.line(18*mm, 14*mm, 192*mm, 14*mm)
    canvas.setFont(FONT, 7.5); canvas.setFillColor(muted)
    canvas.drawString(18*mm, 9*mm, "Programmazione Java - Lezione 8")
    canvas.drawRightString(192*mm, 9*mm, f"{doc.page}")
    canvas.restoreState()

story = []
story += [Spacer(1, 16*mm), P("Appunti operativi", "TitleIT"), P("Lezione 8 - Object, equals, hashCode, clone e relazioni tra classi", "Sub")]
story += [box("Obiettivo", "Alla fine devi saper completare esercizi con classi Java che ridefiniscono <b>toString</b>, <b>equals</b> e <b>hashCode</b>, controllano il tipo con <b>instanceof</b>, copiano oggetti e modellano relazioni di composizione o aggregazione.", HexColor("#FFF7E6")), Spacer(1, 8)]
story += [P("1. La scaletta da usare in ogni esercizio", "H1IT")]
story += bullets(["Leggi prima il programma di prova: ricava costruttori e metodi richiesti.", "Individua i campi: immutabili -> <b>private final</b>; modificabili -> <b>private</b>.", "Decidi se la relazione è <b>è-un</b> (ereditarietà) oppure <b>ha-un</b> (contenimento).", "Scrivi prima il comportamento normale, poi <b>toString</b>, <b>equals</b>, <b>hashCode</b> e infine <b>clone</b>.", "Prova mentalmente alias e riferimenti: chiediti sempre se due variabili puntano allo stesso oggetto."])
story += [P("2. Riferimenti, == ed equals", "H1IT"), P("<b>==</b> confronta i riferimenti. <b>equals</b> deve confrontare il contenuto, ma solo se lo ridefinisci.")]
story += [code('Persona p = new Persona("Anna", "Russo");\nPersona q = new Persona("Anna", "Russo");\n\np == q       // false: due oggetti diversi\np.equals(q)  // true: se equals confronta i campi')]
story += [box("Regola pratica", "Non scrivere <b>equals(Persona)</b> quando devi ridefinire il metodo di Object. La firma corretta è sempre <b>equals(Object)</b>.")]
story += [P("3. Schema pronto per equals(Object)", "H1IT"), code('@Override\npublic boolean equals(Object obj) {\n    if (this == obj) return true;\n    if (obj == null) return false;\n    if (getClass() != obj.getClass()) return false;\n\n    Persona altra = (Persona) obj;\n    return nome.equals(altra.nome)\n            && cognome.equals(altra.cognome);\n}')]
story += [P("Confronta gli oggetti usando <b>equals</b>; usa <b>==</b> solo per primitivi come int, oppure per il controllo iniziale <b>this == obj</b>.")]
story += [P("4. hashCode: deve seguire equals", "H1IT"), code('@Override\npublic int hashCode() {\n    return Objects.hash(nome, cognome);\n}')]
story += [box("Regola obbligatoria", "Se <b>a.equals(b)</b> è true, allora <b>a.hashCode() == b.hashCode()</b>. Usa negli hash gli stessi campi usati in equals.", HexColor("#EAF7EE"))]
story += [P("5. toString", "H1IT"), code('@Override\npublic String toString() {\n    return nome + " " + cognome;\n}\n\nSystem.out.println(persona); // chiama persona.toString()')]
story += [P("Ricorda: anche la concatenazione chiama automaticamente toString. Per gli array usa <b>Arrays.toString(array)</b>, non println(array).")]
story += [P("6. getClass e instanceof", "H1IT"), code('Persona p = new Persona("Anna", "Russo");\nPersona s = new Studente("Luca", "Bianchi", "N123");\n\np.getClass();       // class Persona\ns.getClass();       // class Studente\ns instanceof Persona // true\ns instanceof Studente // true')]
story += [P("Prima del downcast controlla sempre il tipo:") , code('if (x instanceof Studente) {\n    Studente s = (Studente) x;\n    System.out.println(s.getMatricola());\n}')]
story += [P("7. clone e copia superficiale", "H1IT"), code('public class Persona implements Cloneable {\n    @Override\n    public Persona clone()\n            throws CloneNotSupportedException {\n        return (Persona) super.clone();\n    }\n}')]
story += [P("<b>super.clone()</b> crea un nuovo oggetto e copia i campi uno per uno. I campi primitivi vengono copiati; i campi riferimento vengono copiati come riferimenti.")]
story += [P("8. Copia profonda", "H1IT"), code('private Indirizzo indirizzo;\n\n@Override\npublic Persona clone()\n        throws CloneNotSupportedException {\n    Persona copia = (Persona) super.clone();\n    copia.indirizzo = indirizzo.clone();\n    return copia;\n}')]
story += [box("Controllo mentale", "Dopo <b>q = p.clone()</b>, modifica q. Se cambia anche p, la copia è superficiale dove non dovrebbe esserlo. Ogni oggetto interno modificabile deve avere la propria copia.", HexColor("#FFF7E6"))]
story += [P("9. Composizione e aggregazione", "H1IT")]
data = [[P("Tipo", "SmallIT"), P("Chi crea la parte", "SmallIT"), P("La parte vive da sola?", "SmallIT"), P("Esempio", "SmallIT")], [P("Composizione"), P("Il contenitore"), P("No"), P("Auto - Motore")], [P("Aggregazione"), P("Il client"), P("Sì, può essere condivisa"), P("Biblioteca - Libro")]]
t = Table(data, colWidths=[31*mm, 43*mm, 48*mm, 52*mm]); t.setStyle(TableStyle([("BACKGROUND", (0,0), (-1,0), navy), ("TEXTCOLOR", (0,0), (-1,0), colors.white), ("GRID", (0,0), (-1,-1), .4, HexColor("#B8C6CF")), ("VALIGN", (0,0), (-1,-1), "TOP"), ("BACKGROUND", (0,1), (-1,-1), HexColor("#F7FAFC")), ("LEFTPADDING", (0,0), (-1,-1), 6), ("RIGHTPADDING", (0,0), (-1,-1), 6)])); story += [t, Spacer(1,5)]
story += [code('// composizione\npublic Auto(String targa, int cilindrata) {\n    motore = new Motore(cilindrata);\n}\n\n// aggregazione\nLibro l = new Libro("Java", "Autore");\nbiblioteca.aggiungi(l);')]
story += [P("10. Ereditarietà o contenimento?", "H1IT")] + bullets(["<b>Studente è una Persona</b> -> extends.", "<b>Auto ha un Motore</b> -> campo privato e delega.", "Nel dubbio, usa il contenimento se la classe interna non deve diventare parte dell'interfaccia pubblica del contenitore."])
story += [PageBreak(), P("11. Modello completo: Persona con Indirizzo", "H1IT"), P("Questo è lo schema più importante per gli esercizi della lezione. L'indirizzo nasce dentro Persona, quindi è composizione.")]
story += [code('public class Persona implements Cloneable {\n    private final String nome;\n    private final String cognome;\n    private Indirizzo indirizzo;\n\n    public Persona(String nome, String cognome,\n                   String via, String citta) {\n        this.nome = nome;\n        this.cognome = cognome;\n        this.indirizzo = new Indirizzo(via, citta);\n    }\n\n    public String getCitta() {\n        return indirizzo.getCitta();\n    }\n\n    public void trasferisci(String citta) {\n        indirizzo.setCitta(citta);\n    }\n\n    @Override\n    public String toString() {\n        return nome + " " + cognome + ", " + indirizzo;\n    }')]
story += [code('@Override\npublic boolean equals(Object obj) {\n    if (this == obj) return true;\n    if (obj == null) return false;\n    if (getClass() != obj.getClass()) return false;\n\n    Persona altra = (Persona) obj;\n    return nome.equals(altra.nome)\n            && cognome.equals(altra.cognome)\n            && indirizzo.equals(altra.indirizzo);\n}\n\n@Override\npublic int hashCode() {\n    return Objects.hash(nome, cognome, indirizzo);\n}\n\n@Override\npublic Persona clone()\n        throws CloneNotSupportedException {\n    Persona copia = (Persona) super.clone();\n    copia.indirizzo = indirizzo.clone();\n    return copia;\n}')]
story += [P("12. Complex: formule e struttura", "H1IT"), code('public Complex somma(Complex z) {\n    return new Complex(re + z.re, im + z.im);\n}\n\npublic Complex prodotto(Complex z) {\n    double a = re * z.re - im * z.im;\n    double b = re * z.im + im * z.re;\n    return new Complex(a, b);\n}\n\npublic double modulo() {\n    return Math.sqrt(re * re + im * im);\n}')]
story += [P("Per <b>equals</b> sui double usa:") , code('return Double.compare(re, c.re) == 0\n        && Double.compare(im, c.im) == 0;')]
story += [P("13. Errori tipici da evitare", "H1IT")] + bullets(["Usare <b>==</b> per confrontare String o oggetti.", "Scrivere <b>equals(Persona)</b> invece di equals(Object).", "Ridefinire equals ma dimenticare hashCode.", "Fare il cast prima di verificare instanceof.", "Restituire direttamente un campo interno modificabile, creando alias indesiderati.", "Fare solo super.clone() quando dentro l'oggetto ci sono riferimenti modificabili.", "Usare extends quando la relazione corretta è ha-un."])
story += [P("14. Checklist finale prima di consegnare", "H1IT")]
check = [["[ ]", "Il programma di prova compila con i metodi richiesti"], ["[ ]", "I campi sono private e final quando devono essere immutabili"], ["[ ]", "toString produce il formato richiesto"], ["[ ]", "equals ha firma equals(Object) e i quattro controlli"], ["[ ]", "hashCode usa gli stessi campi di equals"], ["[ ]", "Ogni cast è preceduto da instanceof o da un controllo equivalente"], ["[ ]", "clone produce una copia profonda se ci sono oggetti modificabili"], ["[ ]", "La relazione è-un/ha-un è stata scelta correttamente"], ["[ ]", "Ho verificato alias, null, classi diverse e oggetti uguali"]]
ct = Table([[P(a, "SmallIT"), P(b, "BodyIT")] for a,b in check], colWidths=[12*mm, 162*mm]); ct.setStyle(TableStyle([("GRID", (0,0), (-1,-1), .3, HexColor("#D6E0E6")), ("VALIGN", (0,0), (-1,-1), "TOP"), ("BACKGROUND", (0,0), (-1,-1), HexColor("#FAFCFD")), ("LEFTPADDING", (0,0), (-1,-1), 5), ("RIGHTPADDING", (0,0), (-1,-1), 5)])); story += [ct]
story += [Spacer(1, 10), box("Formula da ricordare", "<b>==</b> -> stesso riferimento | <b>equals</b> -> stesso contenuto | <b>hashCode</b> -> stesso hash per oggetti uguali | <b>clone</b> -> nuovo oggetto | <b>composizione</b> -> parte creata dal contenitore | <b>aggregazione</b> -> parte ricevuta dal client", HexColor("#EAF7EE"))]

doc = SimpleDocTemplate(OUT, pagesize=A4, rightMargin=18*mm, leftMargin=18*mm, topMargin=15*mm, bottomMargin=20*mm, title="Appunti esercizi Lezione 8")
doc.build(story, onFirstPage=footer, onLaterPages=footer)
print(OUT)
