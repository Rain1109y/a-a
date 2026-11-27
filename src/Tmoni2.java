import java.lang.reflect.Array;
import java.util.HashMap;

public class Tmoni2 {

    static int compareCards (String firstCards, String secondCards){
        int type1=firstCards.length();
        int type2=secondCards.length();
        int rank1 = "3456789TJQKA2".indexOf(firstCards.charAt(0) )+ 1;
        int rank2 = "3456789TJQKA2".indexOf(secondCards.charAt(0) )+ 1;
        if (rank1 == rank2 && type1 == type2) return 0;

        // 炸弹压任何非炸弹
        if (type1 == 3 && type2 != 3) return 1;
        if (type2 == 3 && type1 != 3) return 2;

        // 单张 vs 对子 → 不能比
        if (type1 != type2) return -1;

        // 炸弹之间: 222 最大, 其余谁大谁赢
        if (type1 == 3) {
            if (rank1 == 13) return 1;
            if (rank2 == 13) return 2;
            return rank1 > rank2 ? 1 : 2;
        }
        // 单张/对子: 2(22) 最大, 其余必须相邻
        if (rank1 == 13) return 1;
        if (rank2 == 13) return 2;
        if (rank1 == rank2 + 1) return 1;
        if (rank2 == rank1 + 1) return 2;
        return -1;
    }
    }

