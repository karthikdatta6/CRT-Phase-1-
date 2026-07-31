int accountBalanceAfterPurchase(int p) {
    if(p%10 == 0){
            return 100 - p;
    }

    if(p%10 >=5){
        for(int i=p;i<100;i++){
            if(i%10==0){
                return 100 - i;
                break;
            }
        }

    }

    if(p%10 == 1){
        return 100 - p + 1 ;
    }
    if(p%10 == 2){
        return 100 - p + 2;
    }
    if(p%10 == 3){
        return 100 - p +3;
    }
    if(p%10==4){
        return 100 - p +4;
    }

    return 0;
}
