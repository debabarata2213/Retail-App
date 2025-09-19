#!/usr/bin/env bash
set -ex

# Swap space before modification
echo "Memory and swap before modification:"
free -h
echo
swapon --show
echo

# Create or resize swap space
SWAP_FILE=$(swapon --show=NAME | tail -n 1); export SWAP_FILE

if test -z "${SWAP_FILE}"; then
  export SWAP_FILE=/swapfile
else
  sudo swapoff "${SWAP_FILE}"
  sudo rm "${SWAP_FILE}"
fi

sudo fallocate -l 12G "${SWAP_FILE}"

sudo chmod 600 "${SWAP_FILE}"
sudo mkswap "${SWAP_FILE}"
sudo swapon "${SWAP_FILE}"

# Swap space after modification
echo "Memory and swap after modification:"
free -h
echo
swapon --show
echo