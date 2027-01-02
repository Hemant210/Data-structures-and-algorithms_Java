class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Queue<String> q = new LinkedList<>();
        HashSet<String> genebank = new HashSet<String>(Arrays.asList(bank));
        int ans = 0;

        q.offer(startGene);

        while (!q.isEmpty()) {
            int size = q.size();
            while (size-- > 0) {
                String gene = q.poll();
                if (gene.equals(endGene))
                    return ans;

                char[] ca = gene.toCharArray();
                for (int i = 0; i < 8; i++) {
                    char oc = ca[i];

                    for (int j = 0; j < 4; j++) {
                        ca[i] = "ACGT".charAt(j);

                        String newGene = new String(ca);
                        if (genebank.contains(newGene)) {
                            q.offer(newGene);
                            genebank.remove(newGene);
                        }
                    }

                    ca[i] = oc;
                }
            }

            ans += 1;
        }

        return -1;
    }
}