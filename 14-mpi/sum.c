#include <stdio.h>
#include <stdlib.h>
#include <mpi.h>

int main(int argc, char *argv[])
{
    int rank, size;
    int N;

    // Initialize MPI
    MPI_Init(&argc, &argv);

    // Get process rank and total processes
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    // Rank 0 takes input
    if (rank == 0)
    {
        printf("Enter size of array: ");
        fflush(stdout);

        scanf("%d", &N);
    }

    // Broadcast array size to all processes
    MPI_Bcast(&N, 1, MPI_INT, 0, MPI_COMM_WORLD);

    // Number of elements per process
    int elements = N / size;

    int *num = NULL;

    if (rank == 0)
    {
        // Allocate memory for full array
        num = (int *)malloc(N * sizeof(int));

        // Input array elements
        printf("Enter %d elements:\n", N);
        fflush(stdout);

        for (int i = 0; i < N; i++)
        {
            scanf("%d", &num[i]);
        }

        printf("\nDistribution at rank %d\n", rank);

        // Send chunks to other processes
        for (int i = 1; i < size; i++)
        {
            MPI_Send(&num[i * elements],
                     elements,
                     MPI_INT,
                     i,
                     1,
                     MPI_COMM_WORLD);
        }

        // Calculate local sum for rank 0
        int local_sum = 0;

        for (int i = 0; i < elements; i++)
        {
            local_sum += num[i];
        }

        printf("Local sum at rank %d = %d\n",
               rank,
               local_sum);

        int total = local_sum;
        int temp;

        // Receive local sums from other processes
        for (int i = 1; i < size; i++)
        {
            MPI_Recv(&temp,
                     1,
                     MPI_INT,
                     i,
                     1,
                     MPI_COMM_WORLD,
                     MPI_STATUS_IGNORE);

            total += temp;
        }

        printf("\nFinal sum = %d\n", total);

        free(num);
    }
    else
    {
        // Allocate memory for received chunk
        int *k = (int *)malloc(elements * sizeof(int));

        // Receive chunk from rank 0
        MPI_Recv(k,
                 elements,
                 MPI_INT,
                 0,
                 1,
                 MPI_COMM_WORLD,
                 MPI_STATUS_IGNORE);

        // Calculate local sum
        int local_sum = 0;

        for (int i = 0; i < elements; i++)
        {
            local_sum += k[i];
        }

        printf("Local sum at rank %d = %d\n",
               rank,
               local_sum);

        // Send local sum back to rank 0
        MPI_Send(&local_sum,
                 1,
                 MPI_INT,
                 0,
                 1,
                 MPI_COMM_WORLD);

        free(k);
    }

    // Finalize MPI
    MPI_Finalize();

    return 0;
}
