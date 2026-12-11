import os, sys
from PIL import Image
import numpy
import matplotlib.pyplot as plt
from sklearn.decomposition import PCA

imgdir = "./yalefaces"

X = []
first = True
# Read all images in the directory
for filename in os.listdir(imgdir):
	# Split filename to get extension to filter out text files
	parts = filename.split('.')
	if parts[1] != 'txt':
		# Open image, resize to 40x40, convert to numpy array and flatten it to get (1,1600) shape
		im = Image.open(imgdir + "/" + filename)
		im = im.resize((40,40))
		im = numpy.atleast_2d(numpy.array(im.getdata(),dtype=numpy.float64))
		# Append to data matrix X
		if len(X) == 0:
			X = im
		else:
			X = numpy.append(X,im,axis=0)

# Shape of X should be (154,1600) where 154 is the number of images in the directory
#print(X.shape)

# Part 1: Perform PCA on data matrix X to obtain eigenvalues and eigenvectors
X_mean = numpy.mean(X, axis=0) 	# Mean of each column
X_centered = X - X_mean			# Center the data	
pca = PCA().fit(X_centered)  	# Fit PCA on data matrix X

# Part 2: Find smallest k such that the k largest eigenvalues sum to at least 95% of the eigenvalues
cumulative_variance = numpy.cumsum(pca.explained_variance_ratio_) 	# Get cumulative variance ratio
k = numpy.argmax(cumulative_variance >= 0.95) + 1  					# +1 because indices start at 0

# Part 3: Project subject02.centerlight onto the k most important principal components
# Load and preprocess the target image
target_image_path = os.path.join(imgdir, "subject02.centerlight")
target_image = Image.open(target_image_path)
target_image = target_image.resize((40,40))
target_image = numpy.array(target_image.getdata(), dtype=numpy.float64).flatten()
# Normalize the image by subtracting the mean of the dataset
target_image_normalized = target_image - X_mean

# Project onto the k most important principal components
pca_k = PCA(n_components=k).fit(X_centered)							# Fit PCA on data matrix X
projected = pca_k.transform(target_image_normalized.reshape(1, -1)) # Project the normalized image

# Part 4: Reconstruct the image using the k most important principal components
reconstructed = pca_k.inverse_transform(projected)

# Part 5: Undo any normalization
reconstructed_image = reconstructed + X_mean

# Part 6: Reshape the original and reconstructed image to 40x40 image
target_image = target_image.reshape(40, 40)
reconstructed_image = reconstructed_image.reshape(40, 40)

# Part 7: Display original and reconstructed images, and output the values of k
plt.subplot(1, 2, 1)
plt.title("Original Image")
plt.imshow(target_image, cmap='gray')
plt.subplot(1, 2, 2)
plt.title(f"Reconstructed Image (k={k})")
plt.imshow(reconstructed_image, cmap='gray')
plt.show()

print(f"Number of principal components \'k\' to retain at least 95% variance: {k}")