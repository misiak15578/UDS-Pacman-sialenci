public enum Smer {
    HORE,
    DOLE,
    VLAVO,
    VPRAVO;
    
    // o kolko sa zmeni x pri pohybe v tomto smere
    public int getDx() {
        if (this == VLAVO) {
            return -1;
        }
 
        if (this == VPRAVO) {
            return 1;
        }
        return 0;
    }
    
    // o kolko sa zmeni y pri pohybe v tomto smere
    public int getDy() {
        if (this == HORE) {
            return -1;
        }

        if (this == DOLE) { 
            return 1;
        }
        return 0;
    }
}
 