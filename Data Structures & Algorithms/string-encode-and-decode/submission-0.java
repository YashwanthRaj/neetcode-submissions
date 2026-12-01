class Solution {

    String breakSequence;

    public Solution(){
        breakSequence = "<>";
    }

    public String encode(List<String> strs) {

        StringBuilder solutionBuilder = new StringBuilder();

        for(String str : strs){
            solutionBuilder.append(str);
            solutionBuilder.append(breakSequence);
        }

        System.out.println(solutionBuilder);

        return solutionBuilder.toString();

    }

    public List<String> decode(String str) {
        List<String> solution = new ArrayList<>();

        StringBuilder temp = new StringBuilder();

        int currentPosition = 0;

        while(currentPosition < str.length()){
            if(str.charAt(currentPosition) == '<' && str.charAt(currentPosition+1) == '>'){
                solution.add(temp.toString());
                temp = new StringBuilder();
                currentPosition += 2;
                continue;
            }

            temp.append(str.charAt(currentPosition));
            currentPosition++;

        }

        return solution;

    }
}
