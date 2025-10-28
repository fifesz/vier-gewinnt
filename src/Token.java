public class Token
    {
        public static final int YELLOW = 1;
        public static final int RED = 2;
        private final int farbe;
                public Token( int farbe)
        {
            this.farbe = farbe;
        }
        public int getFarbe ()
        {
            return farbe;
        }
    }
