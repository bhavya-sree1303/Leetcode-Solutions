#define SIZE 10007

int keys[SIZE];
int values[SIZE];

int hash(long long sum) {
    long long h = sum % SIZE;
    if (h < 0)
        h += SIZE;
    return (int)h;
}

int get(long long sum) {
    int i = hash(sum);

    while (values[i] != 0) {
        if (keys[i] == sum)
            return values[i];

        i = (i + 1) % SIZE;
    }

    return 0;
}

void put(long long sum, int count) {
    int i = hash(sum);

    while (values[i] != 0 && keys[i] != sum) {
        i = (i + 1) % SIZE;
    }

    keys[i] = sum;
    values[i] = count;
}

int dfs(struct TreeNode* root, long long currSum, int targetSum) {
    if (root == NULL)
        return 0;

    currSum += root->val;

    int count = get(currSum - targetSum);

    put(currSum, get(currSum) + 1);

    count += dfs(root->left, currSum, targetSum);
    count += dfs(root->right, currSum, targetSum);

    put(currSum, get(currSum) - 1);

    return count;
}

int pathSum(struct TreeNode* root, int targetSum) {
    for (int i = 0; i < SIZE; i++) {
        keys[i] = 0;
        values[i] = 0;
    }

    put(0, 1);

    return dfs(root, 0, targetSum);
}