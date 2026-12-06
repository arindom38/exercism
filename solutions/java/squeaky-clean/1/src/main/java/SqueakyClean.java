class SqueakyClean {
    static String clean(String identifier) {
        char[] idArr = identifier.toCharArray();
        StringBuilder res = new StringBuilder();
        boolean kebabFlg = false;

        for(char ch : idArr){
            if(Character.isLetter(ch)){
                if(kebabFlg){
                        res.append(Character.toUpperCase(ch));
                        kebabFlg = false;
                }
                else
                    res.append(ch);
            }else if(Character.isDigit(ch)){
                switch(ch){
                    case '4'-> res.append('a');
                    case '3'-> res.append('e');
                    case '0'-> res.append('o');
                    case '1'-> res.append('l');
                    case '7'-> res.append('t');
                    default -> res.append(ch);
                }
            }else if(Character.isWhitespace(ch)){
                res.append('_');
            }else if(ch == '-'){
                kebabFlg = true;
            }
        }

        return res.toString();
    }
}
