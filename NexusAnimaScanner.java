import java.util.*;

public class NexusAnimaScanner {

    static final int[] DX = {0, 0, 1, -1, 1, 1, -1, -1};
    static final int[] DY = {1, -1, 0, 0, 1, -1, 1, -1};

    public static void main(String[] args) {

        String[] gridRaw = {
            "CCXGWXPHLQNKGKUHSLHHDIGZNJWUMWFLJM",
            "SHQUIWCEHPWHUJRBVETEYMADEDBRETZIVF",
            "RBOOLKIGBVBPTIRKUMBFFUXQEOQGWNRUPF",
            "OVOCOXLHHXRXAPBXLAIPVSLTREKOSQLSVZ",
            "IIUNLABLLTDXQHRFGNLWQHWCAFNEZBTFYW",
            "JBGPNLZTCHIMAURAGIHCWGXGMPLUEOICDZ",
            "WGUMFMARSHALBIRDEPSDNLOENDORLXGIML",
            "EFDNPUIMLPKTGGNXTEWUJOVPUQRAQECAMK",
            "COAVOLFKOCRUTESPLLTQHOILBYEJDOMUNP",
            "WAUYODBRTULURQQHNBWRRMXFJPRKDFMURG",
            "XLGMOJXCXLRHRZBANNFOEIECZWYTCOOKLW",
            "SHTLMQSXXTXVWAGMOIKKPNMNXKVCVAUGIP",
            "NAOFAEFLUXSTGHIPTVARUIONIAJTZLEODL",
            "VRSCORSCYTHEWFORNARANPOUSGDJGADSAGF",
            "EDVMECSPRZVGUZRPDDFPISRMDNDZFIMLKY",
            "TYABZDQCKKDTUOPSIMSLLQNBLVFCJALJQI",
            "FCZEEDMUREPSEVILOGPLDYEKMESHSOTETO",
            "FETGRNBWCXFIPZAIHMXMHJCBPOOFOWXTYH",
            "DWRKJAKVHBCAZGOHGXNTDXTZAUMQCUQOEN",
            "BCCBEZOXXQZBACPMRKCIUHETTGUSHNHBYP",
            "WOLLATANNODMYDIOGLIDPNITBEAXZVFTXU",
            "LIQCAWAYBDXVBUZOOKGBPNMSCOBJFDAJNB",
            "UNQWFESAECTRAEHOEJVXGXIPNGLVHWZDVS",
            "HLSPEPOXSQUAGBNXJVTYCAPLESHIRYMOBA",
            "FGAQDMYULBMJGARHSVZQMCRAAZUNECJFIT",
            "CPLQVJDXZZEUMFPUBYLZZRAOHMFBHFJEVM",
            "UHFIRKEAVHPTROBPRAEYSGYNNOMIWMDGCO",
            "BYTPNZVLHMBLAPOCCABWKQPOLXGJKZBSBM",
            "LJPIDOGGIMHVFSINILLOPAMDONEWTNIZUU",
            "AMFTXGXMHZJXDUGJZTDHBDCNSKFKNFIGHD",
            "DFBTZBEIWVLVGNDRCPYDQLTZUXOUAGYVBW",
            "EVOEGPPREHVAHUYZTZJUFPEOLWVQZFRVAK",
            "PKOCLKNJKAEJZABMRGDNCRRVYCFJKIGPGM",
            "KQMEHEPATEFSRPJNNXSPVPGBNLAUVDNKVG"
        };

        char[][] grid = new char[34][34];
        for (int i = 0; i < 34; i++) {
            grid[i] = gridRaw[i].toCharArray();
        }

        List<String> animas = List.of(
            "PUDDLIPUP","TAILEEP","MESMERITH","BUNMAREEN","INKIFOAL","CUMULON",
            "APOLLINIS","FELINOXIE","LUMERIDON","INKICORN","HEARTCEASE","DRAGAMOUR",
            "CORVARIATIO","VULBERRY","NOCTUMBRA","SCORSCYTHE","MUSHGLOOMINI",
            "FAEFLUX","LEPINAMEL","DONUBI","OLIVESPER","SQUAREL","FURRARI",
            "MAGISDRAKE","NOMNOM","PUPANOO","BOBABIRB","EGGNOK","ROSFURCATE",
            "GLAMPA","CHOWPOWND","DAMASQUE","CUBLADE","MARSHALBIRD","PLUMELUNE",
            "MIMOO","RIMECHIME","VIXEMOURNE","BLADEHOUND","EGGLUVS","CHIMAURA",
            "PETRILOG","DONNATALLOW","FRIGULL","STARSPINE","CAMCORGI","KAFFIEND",
            "FOALHARDY","OCTOPOURRI","HOPPELON","MRAVOCADO","CINECHEL","CLOCKED",
            "CATNAPIR","FRAMAMBA","CHOCLLAMOUR","CAPYBUNNER","WAXULA",
            "POMPARROT","HAMBURGOOF","MAGISAKI","BEAUBEANIE","LUMEHART",
            "HUGGLEBEARY","DERPYDILE","UMPURRELLA"
        );

        for (String anima : animas) {
            if (findWord(grid, anima)) {
                System.out.println("FOUND: " + anima);
            }
        }
    }

    static boolean findWord(char[][] grid, String word) {
        int n = grid.length;
        int m = grid[0].length;
        int len = word.length();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                for (int d = 0; d < 8; d++) {
                    int x = i, y = j, k;
                    for (k = 0; k < len; k++) {
                        if (x < 0 || x >= n || y < 0 || y >= m ||
                            grid[x][y] != word.charAt(k)) {
                            break;
                        }
                        x += DX[d];
                        y += DY[d];
                    }
                    if (k == len) return true;
                }
            }
        }
        return false;
    }
}
