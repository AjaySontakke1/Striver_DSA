#include <stdio.h>
void pattern(int n)
{
  for (int i = 0; i < n; i++)
  {
    for (int j = 0; j < n; j++)
    {
      printf("* ");
    }
    printf("\n");
  }
}
int main()
{
  int t;
  printf("Enter the Number how many time loop run: ");
  scanf("%d", &t);
  for (int i = 0; i < t; i++)

  {
    int n;
    printf("Enter the n");
    scanf("%d", &n);
    pattern(n);
  }
}
